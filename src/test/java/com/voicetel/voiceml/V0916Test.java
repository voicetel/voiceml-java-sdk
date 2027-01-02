package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.models.ConversationsV1ConfigAddressList;
import com.voicetel.voiceml.models.ConversationsV1ConversationMessageChannelMetadata;
import com.voicetel.voiceml.models.ConversationsV1ConversationMessageReceipt;
import com.voicetel.voiceml.models.ConversationsV1ServiceConversationMessageReceipt;
import com.voicetel.voiceml.models.ConversationsV1ServiceUserConversation;
import com.voicetel.voiceml.models.ConversationsV1ServiceWebhookConfiguration;
import com.voicetel.voiceml.models.CreateConversationsV1ConversationScopedWebhookRequest;
import com.voicetel.voiceml.models.CreateConversationsV1ServiceConversationScopedWebhookRequest;
import com.voicetel.voiceml.models.UpdateConversationsV1ConversationScopedWebhookRequest;
import com.voicetel.voiceml.models.UpdateConversationsV1ServiceConversationScopedWebhookRequest;
import com.voicetel.voiceml.models.UpdateConversationsV1ServiceUserConversationRequest;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/** Wire-level and model coverage for the canonical 0.9.14 through 0.9.16 changes. */
class V0916Test {

    private static final String CH_SID = "CH" + "a".repeat(32);
    private static final String IM_SID = "IM" + "b".repeat(32);
    private static final String IS_SID = "IS" + "c".repeat(32);
    private static final String US_SID = "US" + "d".repeat(32);
    private static final String WH_SID = "WH" + "e".repeat(32);
    private static final String FW_SID = "FW" + "a".repeat(32);
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static JsonNode spec() throws IOException {
        try (InputStream in = V0916Test.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            assertThat(in).as("vendored OpenAPI resource").isNotNull();
            return MAPPER.readTree(in);
        }
    }

    @Test
    void vendoredSpecHasCurrentVersionCountsAndPublicUrls() throws IOException {
        JsonNode spec = spec();
        assertThat(spec.path("info").path("version").asText()).isEqualTo("0.9.25");
        assertThat(spec.path("paths").size()).isEqualTo(207);
        int operations = 0;
        for (JsonNode path : spec.path("paths")) {
            for (String method : List.of("get", "post", "put", "patch", "delete")) {
                if (path.has(method)) operations++;
            }
        }
        assertThat(operations).isEqualTo(366);
        assertThat(spec.path("info").path("contact").path("url").asText())
                .isEqualTo("https://voiceml.voicetel.com");
        assertThat(spec.path("servers")).hasSize(1);
        assertThat(spec.path("servers").get(0).path("url").asText())
                .isEqualTo("https://voiceml.voicetel.com");
    }

    @Test
    void vendoredSpecHasCanonical0924BalanceDescriptions() throws IOException {
        JsonNode properties = spec().path("paths")
                .path("/2010-04-01/Accounts/{AccountSid}/Balance.json")
                .path("get").path("responses").path("200").path("content")
                .path("application/json").path("schema").path("properties");
        assertThat(properties.path("balance").path("description").asText()).isEqualTo(
                "The balance of the Account, in units specified by the currency. Live from carrier billing "
                        + "when the billing bridge answers; otherwise the fallback stub value 0.00.");
        assertThat(properties.path("currency").path("description").asText()).isEqualTo(
                "The units of currency for the account balance. Live from carrier billing when the billing bridge "
                        + "answers; otherwise the fallback stub value USD.");
    }

    @Test
    void vendoredSpecHasCanonical0925NullableWebhookMethod() throws IOException {
        JsonNode method = spec().path("components").path("schemas")
                .path("ConversationsV1ServiceWebhookConfiguration").path("properties").path("method");
        assertThat(method.path("type").toString()).isEqualTo("[\"string\",\"null\"]");
        assertThat(method.path("enum").toString()).isEqualTo("[\"GET\",\"POST\",null]");

        ConversationsV1ServiceWebhookConfiguration configuration = MAPPER.readValue(
                "{\"method\":null}", ConversationsV1ServiceWebhookConfiguration.class);
        assertThat(configuration.getMethod()).isNull();
    }

    @Test
    void accountAndServiceChannelMetadataFetchDecodeTypedModels() throws IOException {
        String body = "{\"conversation_sid\":\"" + CH_SID + "\",\"message_sid\":\"" + IM_SID + "\","
                + "\"type\":\"sms\",\"data\":{\"num_segments\":1},"
                + "\"url\":\"https://voiceml.voicetel.com/metadata\"}";
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, body).respond(200, body);
            VoicemlClient client = mock.client(0);

            ConversationsV1ConversationMessageChannelMetadata account = client.conversationsV1()
                    .conversations().messages(CH_SID).channelMetadata(IM_SID).fetch();
            ConversationsV1ConversationMessageChannelMetadata service = client.conversationsV1()
                    .services().scope(IS_SID).conversations().messages(CH_SID).channelMetadata(IM_SID).fetch();

            for (ConversationsV1ConversationMessageChannelMetadata metadata : List.of(account, service)) {
                assertThat(metadata.getConversationSid()).isEqualTo(CH_SID);
                assertThat(metadata.getMessageSid()).isEqualTo(IM_SID);
                assertThat(metadata.getType()).isEqualTo("sms");
                assertThat(metadata.getData()).containsEntry("num_segments", 1);
                assertThat(metadata.getUrl()).isEqualTo("https://voiceml.voicetel.com/metadata");
            }
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath)
                    .containsExactly(
                            "GET /v1/Conversations/" + CH_SID + "/Messages/" + IM_SID + "/ChannelMetadata",
                            "GET /v1/Services/" + IS_SID + "/Conversations/" + CH_SID
                                    + "/Messages/" + IM_SID + "/ChannelMetadata");
            assertThat(mock.requests).allSatisfy(r -> {
                assertThat(r.rawQuery).isEmpty();
                assertThat(r.body).isEmpty();
            });
        }
    }

    @Test
    void serviceUserConversationFetchUpdateAndDelete() throws IOException {
        String body = "{\"account_sid\":\"AC" + "f".repeat(32) + "\","
                + "\"chat_service_sid\":\"" + IS_SID + "\",\"user_sid\":\"" + US_SID + "\","
                + "\"conversation_sid\":\"" + CH_SID + "\",\"conversation_state\":\"active\","
                + "\"notification_level\":\"muted\",\"last_read_message_index\":7,"
                + "\"date_created\":\"2026-12-22T09:00:00Z\","
                + "\"date_updated\":\"2026-12-22T10:00:00Z\","
                + "\"url\":\"https://voiceml.voicetel.com/user-conversation\"}";
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, body).respond(200, body).respond(204, null);
            var conversations = mock.client(0).conversationsV1().services().scope(IS_SID)
                    .users().conversations(US_SID);

            ConversationsV1ServiceUserConversation fetched = conversations.fetch(CH_SID);
            ConversationsV1ServiceUserConversation updated = conversations.update(CH_SID,
                    UpdateConversationsV1ServiceUserConversationRequest.builder()
                            .lastReadMessageIndex(7)
                            .lastReadTimestamp("2026-12-22T10:00:00Z")
                            .notificationLevel("muted")
                            .build());
            conversations.delete(CH_SID);

            for (ConversationsV1ServiceUserConversation conversation : List.of(fetched, updated)) {
                assertThat(conversation.getUserSid()).isEqualTo(US_SID);
                assertThat(conversation.getConversationSid()).isEqualTo(CH_SID);
                assertThat(conversation.getNotificationLevel()).isEqualTo("muted");
                assertThat(conversation.getLastReadMessageIndex()).isEqualTo(7);
            }
            String path = "/v1/Services/" + IS_SID + "/Users/" + US_SID + "/Conversations/" + CH_SID;
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath)
                    .containsExactly("GET " + path, "POST " + path, "DELETE " + path);
            WireAssert.exactPairs(mock.requests.get(1).body,
                    "LastReadMessageIndex=7",
                    "LastReadTimestamp=2026-12-22T10%3A00%3A00Z",
                    "NotificationLevel=muted");
            assertThat(mock.requests.get(0).body).isEmpty();
            assertThat(mock.requests.get(2).body).isEmpty();
        }
    }

    @Test
    void allScopedWebhookRequestsEncodeNewDottedFields() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{}").respond(200, "{}").respond(201, "{}").respond(200, "{}");
            VoicemlClient client = mock.client(0);

            client.conversationsV1().conversations().webhooks(CH_SID).create(
                    CreateConversationsV1ConversationScopedWebhookRequest.builder()
                            .target("webhook")
                            .configurationUrl("https://example.com/hook")
                            .configurationMethod("POST")
                            .configurationFlowSid(FW_SID)
                            .configurationFilters(List.of("onMessageAdded", "onMessageUpdated"))
                            .configurationTriggers(List.of("hello", "help"))
                            .configurationReplayAfter(30)
                            .build());
            client.conversationsV1().conversations().webhooks(CH_SID).update(WH_SID,
                    UpdateConversationsV1ConversationScopedWebhookRequest.builder()
                            .configurationUrl("https://example.com/hook")
                            .configurationMethod("POST")
                            .configurationFlowSid(FW_SID)
                            .configurationFilters(List.of("onMessageAdded", "onMessageUpdated"))
                            .configurationTriggers(List.of("hello", "help"))
                            .configurationReplayAfter(30)
                            .build());
            client.conversationsV1().services().scope(IS_SID).conversations().webhooks(CH_SID).create(
                    CreateConversationsV1ServiceConversationScopedWebhookRequest.builder()
                            .target("webhook")
                            .configurationUrl("https://example.com/hook")
                            .configurationMethod("POST")
                            .configurationFlowSid(FW_SID)
                            .configurationFilters(List.of("onMessageAdded", "onMessageUpdated"))
                            .configurationTriggers(List.of("hello", "help"))
                            .configurationReplayAfter(30)
                            .build());
            client.conversationsV1().services().scope(IS_SID).conversations().webhooks(CH_SID).update(WH_SID,
                    UpdateConversationsV1ServiceConversationScopedWebhookRequest.builder()
                            .configurationUrl("https://example.com/hook")
                            .configurationMethod("POST")
                            .configurationFlowSid(FW_SID)
                            .configurationFilters(List.of("onMessageAdded", "onMessageUpdated"))
                            .configurationTriggers(List.of("hello", "help"))
                            .configurationReplayAfter(30)
                            .build());

            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath)
                    .containsExactly(
                            "POST /v1/Conversations/" + CH_SID + "/Webhooks",
                            "POST /v1/Conversations/" + CH_SID + "/Webhooks/" + WH_SID,
                            "POST /v1/Services/" + IS_SID + "/Conversations/" + CH_SID + "/Webhooks",
                            "POST /v1/Services/" + IS_SID + "/Conversations/" + CH_SID
                                    + "/Webhooks/" + WH_SID);
            for (int i = 0; i < mock.requests.size(); i++) {
                MockHttp.Req request = mock.requests.get(i);
                List<String> pairs = new java.util.ArrayList<>(List.of(
                        "Configuration.Url=https%3A%2F%2Fexample.com%2Fhook",
                        "Configuration.Method=POST",
                        "Configuration.FlowSid=" + FW_SID,
                        "Configuration.Filters=onMessageAdded",
                        "Configuration.Filters=onMessageUpdated",
                        "Configuration.Triggers=hello",
                        "Configuration.Triggers=help",
                        "Configuration.ReplayAfter=30"));
                if (i % 2 == 0) pairs.add("Target=webhook");
                WireAssert.exactPairs(request.body, pairs.toArray(String[]::new));
                assertThat(request.body).contains(
                        "Configuration.Filters=onMessageAdded&Configuration.Filters=onMessageUpdated",
                        "Configuration.Triggers=hello&Configuration.Triggers=help");
            }
        }
    }

    @Test
    void nullableReceiptStatusAndRenamedAddressListDecodeCorrectly() throws IOException {
        ConversationsV1ConversationMessageReceipt account = MAPPER.readValue(
                "{\"status\":null}", ConversationsV1ConversationMessageReceipt.class);
        ConversationsV1ServiceConversationMessageReceipt service = MAPPER.readValue(
                "{\"status\":null}", ConversationsV1ServiceConversationMessageReceipt.class);
        assertThat(account.getStatus()).isNull();
        assertThat(service.getStatus()).isNull();

        ConversationsV1ConfigAddressList list = MAPPER.readValue(
                "{\"address_configurations\":[{\"sid\":\"IG" + "f".repeat(32) + "\"}],\"meta\":{}}",
                ConversationsV1ConfigAddressList.class);
        assertThat(list.getAddressConfigurations()).hasSize(1);
        assertThat(list.getAddressConfigurations().get(0).getSid()).isEqualTo("IG" + "f".repeat(32));
        assertThat(MAPPER.writeValueAsString(list)).contains("address_configurations").doesNotContain("\"addresses\"");
    }

    @Test
    void provisionCodeExampleMatchesPatternAndLength() throws IOException {
        JsonNode code = spec().path("components").path("schemas").path("SipProvisionCode")
                .path("properties").path("code");
        assertThat(code.path("example").asText()).isEqualTo("AB23-CDEF");
        assertThat(code.path("minLength").asInt()).isEqualTo(9);
        assertThat(code.path("maxLength").asInt()).isEqualTo(9);
        Pattern pattern = Pattern.compile(code.path("pattern").asText());
        assertThat(pattern.matcher("AB23-CDEF").matches()).isTrue();
    }
}
