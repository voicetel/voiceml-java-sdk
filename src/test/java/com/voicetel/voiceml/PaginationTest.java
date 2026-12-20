package com.voicetel.voiceml;

import com.voicetel.voiceml.exceptions.PaginationException;
import com.voicetel.voiceml.models.Call;
import com.voicetel.voiceml.models.CallList;
import com.voicetel.voiceml.models.ConversationsV1Conversation;
import com.voicetel.voiceml.models.ConversationsV1ConversationList;
import com.voicetel.voiceml.models.ConversationsV1ServiceList;
import com.voicetel.voiceml.models.ListCallsParams;
import com.voicetel.voiceml.models.ListMonitorAlertsParams;
import com.voicetel.voiceml.models.ListPageParams;
import com.voicetel.voiceml.models.MessagingServiceList;
import com.voicetel.voiceml.models.MetaPage;
import com.voicetel.voiceml.models.MonitorV1AlertList;
import com.voicetel.voiceml.models.PricingCountriesList;
import com.voicetel.voiceml.models.VoiceV1ByocTrunkList;
import com.voicetel.voiceml.models.VoiceV1Meta;
import com.voicetel.voiceml.exceptions.ValidationException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** C1: iterators follow the server's links verbatim, lazily, and stop. */
class PaginationTest {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String CALLS = "/2010-04-01/Accounts/" + ACCOUNT + "/Calls.json";

    private static String page(int page, String next, String... sids) {
        StringBuilder items = new StringBuilder();
        for (String sid : sids) {
            if (items.length() > 0) {
                items.append(',');
            }
            items.append("{\"sid\":\"").append(sid).append("\",\"status\":\"completed\"}");
        }
        return "{\"calls\":[" + items + "],\"page\":" + page + ",\"page_size\":2,\"start\":" + (page * 2)
                + ",\"end\":" + (page * 2 + sids.length - 1) + ",\"uri\":\"" + CALLS + "\","
                + "\"first_page_uri\":\"" + CALLS + "?PageSize=2&Page=0\","
                + "\"previous_page_uri\":null,"
                + "\"next_page_uri\":" + (next == null ? "null" : "\"" + next + "\"") + "}";
    }

    @Test
    void followsNextPageUriVerbatimWithPageTokenAndTerminates() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, page(0, CALLS + "?PageSize=2&Page=1&PageToken=PACA02", "CA01", "CA02"))
                .respond(200, page(1, CALLS + "?PageSize=2&Page=2&PageToken=PACA04", "CA03", "CA04"))
                .respond(200, page(2, null, "CA05"));
            List<String> sids = mock.client(0).calls()
                    .iterate(ListCallsParams.builder().pageSize(2).build())
                    .stream().map(Call::getSid).collect(Collectors.toList());
            assertThat(sids).containsExactly("CA01", "CA02", "CA03", "CA04", "CA05");
            assertThat(mock.requests).hasSize(3);
            assertThat(mock.requests.get(0).rawPath).isEqualTo(CALLS);
            assertThat(mock.requests.get(0).rawQuery).isEqualTo("PageSize=2");
            assertThat(mock.requests.get(1).rawPath).isEqualTo(CALLS);
            assertThat(mock.requests.get(1).rawQuery).isEqualTo("PageSize=2&Page=1&PageToken=PACA02");
            assertThat(mock.requests.get(2).rawQuery).isEqualTo("PageSize=2&Page=2&PageToken=PACA04");
            assertThat(mock.requests.get(1).header("Authorization")).startsWith("Basic ");
        }
    }

    @Test
    void isLazyAndStopsWhenTheConsumerStops() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, page(0, CALLS + "?Page=1&PageToken=PA1", "CA01", "CA02"));
            Pager<Call> pager = mock.client(0).calls().iterate();
            assertThat(mock.requests).isEmpty();
            Iterator<Call> it = pager.iterator();
            assertThat(it.next().getSid()).isEqualTo("CA01");
            assertThat(it.next().getSid()).isEqualTo("CA02");
            assertThat(mock.requests).hasSize(1);
            assertThat(pager.stream().limit(1).count()).isEqualTo(1);
            assertThat(mock.requests).hasSize(2);
        }
    }

    @Test
    void stopsOnAnEmptyPageEvenIfItLinksOnward() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, page(0, CALLS + "?Page=1&PageToken=PA1", "CA01"))
                .respond(200, page(1, CALLS + "?Page=2&PageToken=PA2"));
            List<Call> all = new ArrayList<>();
            mock.client(0).calls().iterate().forEach(all::add);
            assertThat(all).hasSize(1);
            assertThat(mock.requests).hasSize(2);
        }
    }

    @Test
    void aLinkThatDoesNotAdvanceRaisesInsteadOfLooping() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            String self = CALLS + "?Page=0";
            mock.respond(200, page(0, self, "CA01")).respond(200, page(0, self, "CA01"));
            Iterator<Call> it = mock.client(0).calls().iterate().iterator();
            it.next();
            it.next();
            assertThatThrownBy(it::hasNext).isInstanceOf(PaginationException.class);
            assertThat(mock.requests).hasSize(2);
        }
    }

    @Test
    void anAbsoluteLinkToAnotherHostIsRefusedWithoutSendingCredentials() throws IOException {
        try (MockHttp mock = new MockHttp(); MockHttp foreign = new MockHttp()) {
            mock.respond(200, page(0, foreign.url() + CALLS + "?Page=1", "CA01"));
            Iterator<Call> it = mock.client(0).calls().iterate().iterator();
            it.next();
            assertThatThrownBy(it::hasNext).isInstanceOf(PaginationException.class)
                    .hasMessageContaining("not the configured host");
            assertThat(foreign.requests).isEmpty();
        }
    }

    @Test
    void nextPageHelperFollowsTheLinkAndReturnsNullAtTheEnd() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, page(0, CALLS + "?Page=1&PageToken=PA1", "CA01"))
                .respond(200, page(1, null, "CA02"));
            VoicemlClient client = mock.client(0);
            CallList first = client.calls().list();
            CallList second = client.nextPage(first, CallList.class);
            assertThat(second.getCalls()).extracting(Call::getSid).containsExactly("CA02");
            assertThat(mock.requests.get(1).rawQuery).isEqualTo("Page=1&PageToken=PA1");
            assertThat(client.nextPage(second, CallList.class)).isNull();
            assertThat(mock.requests).hasSize(2);
        }
    }

    @Test
    void v1ListsFollowMetaNextPageUrlOnTheirOwnHostOnly() throws IOException {
        try (MockHttp base = new MockHttp(); MockHttp conv = new MockHttp(); MockHttp foreign = new MockHttp()) {
            String next = conv.url() + "/v1/Conversations?PageSize=1&Page=1&PageToken=PTx";
            conv.respond(200, "{\"conversations\":[{\"sid\":\"CH1\"}],\"meta\":{\"page\":0,\"page_size\":1,"
                    + "\"next_page_url\":\"" + next + "\",\"key\":\"conversations\"}}")
                .respond(200, "{\"conversations\":[{\"sid\":\"CH2\"}],\"meta\":{\"page\":1,\"page_size\":1,"
                    + "\"next_page_url\":\"" + foreign.url() + "/v1/Conversations?Page=2\",\"key\":\"conversations\"}}");
            VoicemlClient client = VoicemlClient.builder().accountSid(ACCOUNT).apiKey("k")
                    .baseUrl(base.url()).conversationsBaseUrl(conv.url()).maxRetries(0).build();
            ConversationsV1ConversationList first = client.conversationsV1().conversations()
                    .list(ListPageParams.builder().pageSize(1).build());
            assertThat(conv.requests.get(0).rawQuery).isEqualTo("PageSize=1");
            ConversationsV1ConversationList second = client.nextPage(first, ConversationsV1ConversationList.class);
            assertThat(second.getConversations()).extracting(ConversationsV1Conversation::getSid).containsExactly("CH2");
            assertThat(conv.requests.get(1).rawQuery).isEqualTo("PageSize=1&Page=1&PageToken=PTx");
            assertThatThrownBy(() -> client.nextPage(second, ConversationsV1ConversationList.class))
                    .isInstanceOf(PaginationException.class);
            assertThat(foreign.requests).isEmpty();
            assertThat(base.requests).isEmpty();
        }
    }

    @Test
    void voiceCanonicalContinuationUsesTheConfiguredBaseOrigin() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            assertCanonicalTwoPage(mock.client(0), mock,
                    c -> c.voiceV1().byocTrunks().list(ListPageParams.builder().pageSize(1).build()),
                    VoiceV1ByocTrunkList.class, "byoc_trunks", "{\"sid\":\"BY1\"}", "{\"sid\":\"BY2\"}",
                    "https://voice.twilio.com/v1/ByocTrunks?PageSize=1&PageToken=PABY1&Page=1",
                    "/v1/ByocTrunks", "PageSize=1&PageToken=PABY1&Page=1");
        }
    }

    @Test
    void monitorCanonicalContinuationUsesTheConfiguredBaseOrigin() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            assertCanonicalTwoPage(mock.client(0), mock,
                    c -> c.monitorV1().alerts().list(ListMonitorAlertsParams.builder().pageSize(1).build()),
                    MonitorV1AlertList.class, "alerts", "{\"sid\":\"NO1\"}", "{\"sid\":\"NO2\"}",
                    "https://monitor.twilio.com/v1/Alerts?PageSize=1&PageToken=PBNO1&Page=1",
                    "/v1/Alerts", "PageSize=1&PageToken=PBNO1&Page=1");
        }
    }

    @Test
    void pricingCanonicalContinuationUsesTheConfiguredBaseOrigin() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            assertCanonicalTwoPage(mock.client(0), mock,
                    c -> c.pricing().v1().voice().countries().list(1),
                    PricingCountriesList.class, "countries", "{\"iso_country\":\"US\"}",
                    "{\"iso_country\":\"CA\"}",
                    "https://pricing.twilio.com/v1/Voice/Countries?PageSize=1&PageToken=DNUS&Page=1",
                    "/v1/Voice/Countries", "PageSize=1&PageToken=DNUS&Page=1");
        }
    }

    @Test
    void messagingAndConversationsCanonicalContinuationsKeepTheirProductRouting() throws IOException {
        try (MockHttp base = new MockHttp(); MockHttp messaging = new MockHttp();
                MockHttp conversations = new MockHttp()) {
            VoicemlClient client = VoicemlClient.builder().accountSid(ACCOUNT).apiKey("k")
                    .baseUrl(base.url()).messagingBaseUrl(messaging.url())
                    .conversationsBaseUrl(conversations.url()).maxRetries(0).build();
            assertCanonicalTwoPage(client, messaging, c -> c.messagingV1().services().list(1),
                    MessagingServiceList.class, "services", "{\"sid\":\"MG1\"}", "{\"sid\":\"MG2\"}",
                    "https://messaging.twilio.com/v1/Services?PageSize=1&PageToken=PTMG1&Page=1",
                    "/v1/Services", "PageSize=1&PageToken=PTMG1&Page=1");

            String token = "PTeyJvcmRlciI6bnVsbCwidG9rZW4iOiJleUpyWlhraU9pSkpVMkZoWVdGaFlXRmhZV0ZoWVdGaFlXRmhZV0ZoWVdGaFlXRmhZV0ZoWVdGaElpd2lhVzVrWlhnaU9uUnlkV1Y5In0=";
            String encodedToken = token.substring(0, token.length() - 1) + "%3D";
            assertCanonicalTwoPage(client, conversations,
                    c -> c.conversationsV1().services().list(ListPageParams.builder().pageSize(1).build()),
                    ConversationsV1ServiceList.class, "services", "{\"sid\":\"IS1\"}", "{\"sid\":\"IS2\"}",
                    "https://conversations.twilio.com/v1/Services?PageSize=1&PageToken=" + encodedToken + "&Page=1",
                    "/v1/Services", "PageSize=1&PageToken=" + encodedToken + "&Page=1");
            assertThat(base.requests).isEmpty();
        }
    }

    @Test
    void canonicalPaginationAliasesRejectWrongSchemesPortsAndLookalikeHosts() throws IOException {
        try (MockHttp mock = new MockHttp(); MockHttp foreign = new MockHttp()) {
            VoicemlClient client = mock.client(0);
            List<String> refused = List.of(
                    "http://voice.twilio.com/v1/ByocTrunks?Page=1",
                    "https://voice.twilio.com:444/v1/ByocTrunks?Page=1",
                    "https://voice.twilio.com.evil.invalid/v1/ByocTrunks?Page=1",
                    "https://user@voice.twilio.com/v1/ByocTrunks?Page=1",
                    "https://voice.twilio.com@" + foreign.url().substring("http://".length())
                            + "/v1/ByocTrunks?Page=1");
            for (String link : refused) {
                VoiceV1ByocTrunkList first = new VoiceV1ByocTrunkList();
                VoiceV1Meta meta = new VoiceV1Meta();
                meta.setNextPageUrl(link);
                first.setMeta(meta);
                assertThatThrownBy(() -> client.nextPage(first, VoiceV1ByocTrunkList.class))
                        .isInstanceOf(PaginationException.class);
            }
            assertThat(mock.requests).isEmpty();
            assertThat(foreign.requests).isEmpty();
        }
    }

    private static <P extends MetaPage> void assertCanonicalTwoPage(
            VoicemlClient client, MockHttp server, Function<VoicemlClient, P> list, Class<P> type,
            String key, String firstItem, String secondItem, String next, String path, String query) {
        server.respond(200, metaPage(key, firstItem, next))
                .respond(200, metaPage(key, secondItem, null));
        P first = list.apply(client);
        P second = client.nextPage(first, type);
        assertThat(second).isNotNull();
        assertThat(client.nextPage(second, type)).isNull();
        assertThat(server.requests).hasSize(2);
        MockHttp.Req pageTwo = server.requests.get(1);
        assertThat(pageTwo.rawPath).isEqualTo(path);
        assertThat(pageTwo.rawQuery).isEqualTo(query);
        assertThat(pageTwo.header("Authorization")).startsWith("Basic ");
    }

    private static String metaPage(String key, String item, String next) {
        return "{\"" + key + "\":[" + item + "],\"meta\":{\"page_size\":1,\"next_page_url\":"
                + (next == null ? "null" : "\"" + next + "\"") + "}}";
    }

    @Test
    void pageSizeOnlyListsRejectPageAndPageToken() {
        VoicemlClient client = VoicemlClient.builder().accountSid(ACCOUNT).apiKey("k")
                .baseUrl("http://127.0.0.1:9").build();
        // The Assistants lists declare PageSize alone; the Voice, Pricing, Conversations and
        // Monitor lists accept Page / PageToken since canonical 0.9.7 (see V098Test).
        assertThatThrownBy(() -> client.assistantsV1().sessions()
                .list(ListPageParams.builder().page(2).build()))
                .isInstanceOf(ValidationException.class);
        assertThatThrownBy(() -> client.assistantsV1().sessions()
                .list(ListPageParams.builder().pageToken("PT1").build()))
                .isInstanceOf(ValidationException.class);
    }
}
