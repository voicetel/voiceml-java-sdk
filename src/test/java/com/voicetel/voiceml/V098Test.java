package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.exceptions.ValidationException;
import com.voicetel.voiceml.models.Application;
import com.voicetel.voiceml.models.CreateCallRequest;
import com.voicetel.voiceml.models.CreateIncomingPhoneNumberRequest;
import com.voicetel.voiceml.models.CreateMessagingServiceRequest;
import com.voicetel.voiceml.models.CreateParticipantRequest;
import com.voicetel.voiceml.models.CreateTypedIncomingPhoneNumberRequest;
import com.voicetel.voiceml.models.ListConversationsV1ParticipantConversationsParams;
import com.voicetel.voiceml.models.ListConversationsV1ServiceBindingsParams;
import com.voicetel.voiceml.models.ListConversationsV1ServiceParticipantConversationsParams;
import com.voicetel.voiceml.models.ListMonitorAlertsParams;
import com.voicetel.voiceml.models.ListPageParams;
import com.voicetel.voiceml.models.NotificationFetch;
import com.voicetel.voiceml.models.PricingPhoneNumberCountry;
import com.voicetel.voiceml.models.RecordingAudio;
import com.voicetel.voiceml.models.UpdateAccountRequest;
import com.voicetel.voiceml.models.UpdateConferenceRequest;
import com.voicetel.voiceml.models.UpdateIncomingPhoneNumberRequest;
import com.voicetel.voiceml.models.UpdateMessagingServiceRequest;
import com.voicetel.voiceml.models.UpdateParticipantRequest;
import com.voicetel.voiceml.models.UpdateSipDomainRecordingRequest;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsCountry;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Wire-level coverage for the canonical 0.9.8 request fields, models and Idempotency-Key header. */
class V098Test {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String A = "/2010-04-01/Accounts/" + ACCOUNT;
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static VoicemlClient allHosts(MockHttp mock) {
        return VoicemlClient.builder()
                .accountSid(ACCOUNT)
                .apiKey("test-secret-key")
                .baseUrl(mock.url())
                .messagingBaseUrl(mock.url())
                .conversationsBaseUrl(mock.url())
                .maxRetries(0)
                .build();
    }

    private static JsonNode spec() throws IOException {
        try (InputStream in = V098Test.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            return MAPPER.readTree(in);
        }
    }

    @Test
    void vendoredSpecIsCanonical099() throws IOException {
        assertThat(spec().path("info").path("version").asText()).isEqualTo("0.9.20");
        assertThat(Version.VERSION).isEqualTo("0.9.20");
    }

    @Test
    void participantCreateSendsRecordingDetectionAndWaitFields() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"call_sid\":\"CA1\",\"conference_sid\":\"CF1\"}");
            mock.client(0).conferences().createParticipant("CF1", CreateParticipantRequest.builder()
                    .from("+15005550006")
                    .to("+15005550007")
                    .beep("onEnter")
                    .waitUrl("https://example.com/wait")
                    .waitMethod("GET")
                    .maxParticipants(10)
                    .record(true)
                    .recordingChannels("dual")
                    .recordingTrack("inbound")
                    .recordingStatusCallback("https://example.com/rec")
                    .recordingStatusCallbackMethod("GET")
                    .trim("do-not-trim")
                    .conferenceRecord("record-from-start")
                    .conferenceTrim("trim-silence")
                    .conferenceRecordingStatusCallback("https://example.com/crec")
                    .conferenceRecordingStatusCallbackMethod("POST")
                    .conferenceRecordingStatusCallbackEvent(List.of("in-progress", "completed"))
                    .machineDetection("DetectMessageEnd")
                    .machineDetectionTimeout(30)
                    .machineDetectionSpeechThreshold(2400)
                    .machineDetectionSpeechEndThreshold(1200)
                    .machineDetectionSilenceTimeout(5000)
                    .amdStatusCallback("https://example.com/amd")
                    .amdStatusCallbackMethod("POST")
                    .build());
            MockHttp.Req r = mock.only();
            assertThat(r.method + " " + r.rawPath).isEqualTo("POST " + A + "/Conferences/CF1/Participants.json");
            WireAssert.exactPairs(r.body,
                    "From=%2B15005550006", "To=%2B15005550007", "Beep=onEnter",
                    "WaitUrl=https%3A%2F%2Fexample.com%2Fwait", "WaitMethod=GET", "MaxParticipants=10",
                    "Record=true", "RecordingChannels=dual", "RecordingTrack=inbound",
                    "RecordingStatusCallback=https%3A%2F%2Fexample.com%2Frec", "RecordingStatusCallbackMethod=GET",
                    "Trim=do-not-trim", "ConferenceRecord=record-from-start", "ConferenceTrim=trim-silence",
                    "ConferenceRecordingStatusCallback=https%3A%2F%2Fexample.com%2Fcrec",
                    "ConferenceRecordingStatusCallbackMethod=POST",
                    "ConferenceRecordingStatusCallbackEvent=in-progress",
                    "ConferenceRecordingStatusCallbackEvent=completed",
                    "MachineDetection=DetectMessageEnd", "MachineDetectionTimeout=30",
                    "MachineDetectionSpeechThreshold=2400", "MachineDetectionSpeechEndThreshold=1200",
                    "MachineDetectionSilenceTimeout=5000", "AmdStatusCallback=https%3A%2F%2Fexample.com%2Famd",
                    "AmdStatusCallbackMethod=POST");
        }
    }

    @Test
    void participantAndConferenceUpdatesSendOnlyWhatIsSet() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"call_sid\":\"CA1\"}")
                    .respond(200, "{\"sid\":\"CF1\"}")
                    .respond(200, "{\"sid\":\"CF1\"}")
                    .respond(200, "{\"sid\":\"CF1\"}");
            VoicemlClient client = mock.client(0);
            client.conferences().updateParticipant("CF1", "CA1", UpdateParticipantRequest.builder()
                    .announceUrl("https://example.com/announce")
                    .announceMethod("GET")
                    .holdUrl("https://example.com/hold")
                    .holdMethod("POST")
                    .beepOnExit(false)
                    .endConferenceOnExit(true)
                    .build());
            client.conferences().update("CF1", UpdateConferenceRequest.builder()
                    .announceUrl("https://example.com/all")
                    .announceMethod("POST")
                    .build());
            client.conferences().update("CF1", UpdateConferenceRequest.builder().status("completed").build());
            client.conferences().end("CF1");

            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "POST " + A + "/Conferences/CF1/Participants/CA1.json",
                    "POST " + A + "/Conferences/CF1.json",
                    "POST " + A + "/Conferences/CF1.json",
                    "POST " + A + "/Conferences/CF1.json");
            WireAssert.exactPairs(mock.requests.get(0).body,
                    "AnnounceUrl=https%3A%2F%2Fexample.com%2Fannounce", "AnnounceMethod=GET",
                    "HoldUrl=https%3A%2F%2Fexample.com%2Fhold", "HoldMethod=POST",
                    "BeepOnExit=false", "EndConferenceOnExit=true");
            WireAssert.exactPairs(mock.requests.get(1).body,
                    "AnnounceUrl=https%3A%2F%2Fexample.com%2Fall", "AnnounceMethod=POST");
            WireAssert.exactPairs(mock.requests.get(2).body, "Status=completed");
            WireAssert.exactPairs(mock.requests.get(3).body, "Status=completed");
            UpdateConferenceRequest empty = UpdateConferenceRequest.builder().build();
            assertThat(empty.toForm()).isEmpty();
            assertThat(empty.getStatus()).isNull();
            assertThat(empty.getAnnounceUrl()).isNull();
            assertThat(empty.getAnnounceMethod()).isNull();
        }
    }

    @Test
    void incomingPhoneNumberRoutingAndCallerIdLookup() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"PN1\"}");
            VoicemlClient client = mock.client(0);
            CreateTypedIncomingPhoneNumberRequest typed = CreateTypedIncomingPhoneNumberRequest.builder()
                    .phoneNumber("+15005550006")
                    .voiceUrl("https://example.com/v")
                    .voiceMethod("POST")
                    .voiceFallbackUrl("https://example.com/vf")
                    .voiceFallbackMethod("GET")
                    .voiceApplicationSid("AP11111111111111111111111111111111")
                    .voiceCallerIdLookup(true)
                    .smsUrl("https://example.com/s")
                    .smsMethod("POST")
                    .smsFallbackUrl("https://example.com/sf")
                    .smsFallbackMethod("GET")
                    .smsApplicationSid("AP22222222222222222222222222222222")
                    .statusCallback("https://example.com/st")
                    .statusCallbackMethod("POST")
                    .build();
            client.incomingPhoneNumbers().createLocal(typed);
            client.incomingPhoneNumbers().createMobile(typed);
            client.incomingPhoneNumbers().createTollFree(typed);
            client.incomingPhoneNumbers().create(CreateIncomingPhoneNumberRequest.builder()
                    .phoneNumber("+15005550006").voiceCallerIdLookup(false).build());
            client.incomingPhoneNumbers().update("PN1",
                    UpdateIncomingPhoneNumberRequest.builder().voiceCallerIdLookup(true).build());

            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "POST " + A + "/IncomingPhoneNumbers/Local.json",
                    "POST " + A + "/IncomingPhoneNumbers/Mobile.json",
                    "POST " + A + "/IncomingPhoneNumbers/TollFree.json",
                    "POST " + A + "/IncomingPhoneNumbers.json",
                    "POST " + A + "/IncomingPhoneNumbers/PN1.json");
            for (int i = 0; i < 3; i++) {
                WireAssert.exactPairs(mock.requests.get(i).body,
                        "PhoneNumber=%2B15005550006", "VoiceUrl=https%3A%2F%2Fexample.com%2Fv", "VoiceMethod=POST",
                        "VoiceFallbackUrl=https%3A%2F%2Fexample.com%2Fvf", "VoiceFallbackMethod=GET",
                        "VoiceApplicationSid=AP11111111111111111111111111111111", "VoiceCallerIdLookup=true",
                        "SmsUrl=https%3A%2F%2Fexample.com%2Fs", "SmsMethod=POST",
                        "SmsFallbackUrl=https%3A%2F%2Fexample.com%2Fsf", "SmsFallbackMethod=GET",
                        "SmsApplicationSid=AP22222222222222222222222222222222",
                        "StatusCallback=https%3A%2F%2Fexample.com%2Fst", "StatusCallbackMethod=POST");
            }
            WireAssert.exactPairs(mock.requests.get(3).body, "PhoneNumber=%2B15005550006", "VoiceCallerIdLookup=false");
            WireAssert.exactPairs(mock.requests.get(4).body, "VoiceCallerIdLookup=true");
            assertThat(typed.getVoiceCallerIdLookup()).isTrue();
            assertThat(typed.getSmsApplicationSid()).isEqualTo("AP22222222222222222222222222222222");
            assertThat(typed.getStatusCallbackMethod()).isEqualTo("POST");
        }
    }

    @Test
    void recordingAudioRequestedChannels() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(new MockHttp.Resp(200, "RIFF").header("Content-Type", "audio/wav"));
            VoicemlClient client = mock.client(0);
            RecordingAudio dual = client.recordings().getAudio("RE1", 2);
            client.recordings().getAudio("RE1", null);
            client.recordings().getAudio("RE1");

            assertThat(dual.getContentType()).isEqualTo("audio/wav");
            assertThat(mock.requests).extracting(r -> r.rawPath + "?" + r.rawQuery).containsExactly(
                    A + "/Recordings/RE1.wav?RequestedChannels=2",
                    A + "/Recordings/RE1.wav?",
                    A + "/Recordings/RE1.wav?");
        }
    }

    @Test
    void voicemlExtensionsRetentionBackupAndAdvancedOptOut() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"sid\":\"" + ACCOUNT + "\"}")
                    .respond(201, "{\"sid\":\"MG1\"}")
                    .respond(200, "{\"sid\":\"MG1\"}");
            VoicemlClient client = allHosts(mock);
            client.accounts().update(UpdateAccountRequest.builder().retentionBackupEnabled(true).build());
            client.messagingV1().services().create(CreateMessagingServiceRequest.builder()
                    .friendlyName("svc").advancedOptOut(true).build());
            client.messagingV1().services().update("MG1",
                    UpdateMessagingServiceRequest.builder().advancedOptOut(false).build());

            assertThat(MAPPER.readTree(mock.requests.get(0).body))
                    .isEqualTo(MAPPER.readTree("{\"RetentionBackupEnabled\":true}"));
            WireAssert.exactPairs(mock.requests.get(1).body, "FriendlyName=svc", "AdvancedOptOut=true");
            WireAssert.exactPairs(mock.requests.get(2).body, "AdvancedOptOut=false");
            assertThat(UpdateAccountRequest.builder().retentionBackupEnabled(true).build().getRetentionBackupEnabled())
                    .isTrue();
        }
    }

    @Test
    void v1AndV2ListsSendPageAndPageToken() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"meta\":{\"next_page_url\":null}}");
            VoicemlClient client = allHosts(mock);
            ListPageParams paging = ListPageParams.builder().page(1).pageSize(5).pageToken("PT1").build();
            client.conversationsV1().conversations().list(paging);
            client.voiceV1().byocTrunks().list(paging);
            client.pricing().v1().phoneNumbers().countries().list(paging);
            client.pricing().v2().voice().countries().list(paging);
            client.monitorV1().alerts().list(ListMonitorAlertsParams.builder()
                    .logLevel("error").page(1).pageSize(5).pageToken("PT1").build());
            client.conversationsV1().participantConversations().list(
                    ListConversationsV1ParticipantConversationsParams.builder()
                            .identity("alice").page(1).pageSize(5).pageToken("PT1").build());
            client.conversationsV1().services().scope("IS1").participantConversations().list(
                    ListConversationsV1ServiceParticipantConversationsParams.builder()
                            .identity("alice").page(1).pageSize(5).pageToken("PT1").build());
            client.conversationsV1().services().scope("IS1").bindings().list(
                    ListConversationsV1ServiceBindingsParams.builder()
                            .identity(java.util.List.of("alice")).page(1).pageSize(5).pageToken("PT1").build());

            assertThat(mock.requests).extracting(r -> r.rawPath).containsExactly(
                    "/v1/Conversations", "/v1/ByocTrunks", "/v1/PhoneNumbers/Countries", "/v2/Voice/Countries",
                    "/v1/Alerts", "/v1/ParticipantConversations", "/v1/Services/IS1/ParticipantConversations",
                    "/v1/Services/IS1/Bindings");
            for (int i = 0; i < 4; i++) {
                WireAssert.exactPairs(mock.requests.get(i).rawQuery, "Page=1", "PageSize=5", "PageToken=PT1");
            }
            WireAssert.exactPairs(mock.requests.get(4).rawQuery,
                    "LogLevel=error", "Page=1", "PageSize=5", "PageToken=PT1");
            for (int i = 5; i < 8; i++) {
                WireAssert.exactPairs(mock.requests.get(i).rawQuery,
                        "Identity=alice", "Page=1", "PageSize=5", "PageToken=PT1");
            }
            ListMonitorAlertsParams alerts = ListMonitorAlertsParams.builder().page(2).pageToken("T").build();
            assertThat(alerts.getPage()).isEqualTo(2);
            assertThat(alerts.getPageToken()).isEqualTo("T");

            // The Assistants lists still declare PageSize alone.
            assertThatThrownBy(() -> client.assistantsV1().sessions().list(paging))
                    .isInstanceOf(ValidationException.class);
        }
    }

    @Test
    void alertsIterateFollowsNextPageUrl() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"alerts\":[{\"sid\":\"NO1\"}],\"meta\":{\"next_page_url\":\""
                            + mock.url() + "/v1/Alerts?Page=1&PageSize=1&PageToken=PT1\"}}")
                    .respond(200, "{\"alerts\":[{\"sid\":\"NO2\"}],\"meta\":{\"next_page_url\":null}}");
            List<String> sids = new ArrayList<>();
            mock.client(0).monitorV1().alerts().iterate(ListMonitorAlertsParams.builder().pageSize(1).build())
                    .forEach(a -> sids.add(a.getSid()));
            assertThat(sids).containsExactly("NO1", "NO2");
            assertThat(mock.requests.get(1).rawQuery).isEqualTo("Page=1&PageSize=1&PageToken=PT1");
        }
    }

    @Test
    void newResponseFieldsAndNullableBodies() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"sid\":\"AP1\",\"public_application_connect_enabled\":true}")
                    .respond(200, "{\"sid\":\"NO1\",\"request_variables\":\"a=b\",\"response_body\":\"oops\","
                            + "\"response_headers\":\"X-A: 1\"}")
                    .respond(200, "{\"sid\":\"NO2\",\"request_variables\":null,\"response_body\":null,"
                            + "\"response_headers\":null}")
                    .respond(200, "{\"country\":null,\"iso_country\":null,\"phone_number_prices\":null,"
                            + "\"price_unit\":null,\"url\":null}");
            VoicemlClient client = mock.client(0);
            Application app = client.applications().get("AP1");
            NotificationFetch stored = client.notifications().get("NO1");
            NotificationFetch bare = client.calls().getNotification("CA1", "NO2");
            PricingPhoneNumberCountry none = client.pricing().v1().phoneNumbers().countries().fetch("ZZ");

            assertThat(app.getPublicApplicationConnectEnabled()).isTrue();
            assertThat(stored.getSid()).isEqualTo("NO1");
            assertThat(stored.getRequestVariables()).isEqualTo("a=b");
            assertThat(stored.getResponseBody()).isEqualTo("oops");
            assertThat(stored.getResponseHeaders()).isEqualTo("X-A: 1");
            assertThat(bare.getRequestVariables()).isNull();
            assertThat(bare.getResponseBody()).isNull();
            assertThat(bare.getResponseHeaders()).isNull();
            assertThat(none.getCountry()).isNull();
            assertThat(none.getIsoCountry()).isNull();
            assertThat(none.getPhoneNumberPrices()).isNull();
            assertThat(none.getPriceUnit()).isNull();
            assertThat(none.getUrl()).isNull();
            assertThat(mock.requests).extracting(r -> r.rawPath).containsExactly(
                    A + "/Applications/AP1.json", A + "/Notifications/NO1.json",
                    A + "/Calls/CA1/Notifications/NO2.json", "/v1/PhoneNumbers/Countries/ZZ");
        }
        VoiceV1DialingPermissionsCountry country =
                MAPPER.readValue("{\"country_codes\":null}", VoiceV1DialingPermissionsCountry.class);
        assertThat(country.getCountryCodes()).isNull();
        assertThat(new VoiceV1DialingPermissionsCountry().getCountryCodes()).isEmpty();
        assertThat(new PricingPhoneNumberCountry().getPhoneNumberPrices()).isEmpty();
    }

    @Test
    void idempotencyKeyRidesOnlyOnDeclaringPosts() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"CA1\"}");
            VoicemlClient client = allHosts(mock);
            VoicemlClient keyed = client.withIdempotencyKey("order-1042");
            CreateCallRequest call = CreateCallRequest.builder()
                    .to("+15005550006").from("+15005550007").url("https://example.com/t").build();
            keyed.calls().create(call);
            keyed.calls().get("CA1");
            keyed.messagingV1().services().create(CreateMessagingServiceRequest.builder().friendlyName("s").build());
            keyed.sip().domains().updateRecording("SD1", UpdateSipDomainRecordingRequest.builder().mode("do-not-record").build());
            keyed.accounts().update(UpdateAccountRequest.builder().friendlyName("n").build());
            client.calls().create(call);

            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath + " " + r.header("Idempotency-Key"))
                    .containsExactly(
                            "POST " + A + "/Calls.json order-1042",
                            "GET " + A + "/Calls/CA1.json null",
                            "POST /v1/Services null",
                            "POST " + A + "/SIP/Domains/SD1/Recording.json null",
                            "POST " + A + ".json order-1042",
                            "POST " + A + "/Calls.json null");
        }
        VoicemlClient client = VoicemlClient.builder().accountSid(ACCOUNT).apiKey("k").build();
        assertThatThrownBy(() -> client.withIdempotencyKey("")).isInstanceOf(ValidationException.class)
                .hasMessageContaining("Idempotency-Key");
        assertThatThrownBy(() -> client.withIdempotencyKey(null)).isInstanceOf(ValidationException.class);
    }

    @Test
    void idempotencyKeyRuleMatchesEverySpecOperation() throws IOException {
        JsonNode spec = spec();
        JsonNode sharedParams = spec.path("components").path("parameters");
        List<String> mismatches = new ArrayList<>();
        int declaring = 0;
        Iterator<Map.Entry<String, JsonNode>> paths = spec.path("paths").properties().iterator();
        while (paths.hasNext()) {
            Map.Entry<String, JsonNode> p = paths.next();
            Iterator<Map.Entry<String, JsonNode>> ops = p.getValue().properties().iterator();
            while (ops.hasNext()) {
                Map.Entry<String, JsonNode> op = ops.next();
                if (op.getKey().equals("parameters")) {
                    continue;
                }
                boolean declares = false;
                List<JsonNode> params = new ArrayList<>();
                op.getValue().path("parameters").forEach(params::add);
                p.getValue().path("parameters").forEach(params::add);
                for (JsonNode prm : params) {
                    JsonNode resolved = prm.has("$ref")
                            ? sharedParams.path(prm.get("$ref").asText().replaceFirst(".*/", "")) : prm;
                    if ("header".equals(resolved.path("in").asText())
                            && "Idempotency-Key".equals(resolved.path("name").asText())) {
                        declares = true;
                    }
                }
                String method = op.getKey().toUpperCase(java.util.Locale.ROOT);
                String concrete = p.getKey().replaceAll("\\{[^}]+}", "X1");
                if (declares) {
                    declaring++;
                }
                if (Transport.acceptsIdempotencyKey(method, concrete) != declares) {
                    mismatches.add(method + " " + p.getKey() + " declares=" + declares);
                }
            }
        }
        assertThat(mismatches).isEmpty();
        assertThat(declaring).isEqualTo(55);
        assertThat(Transport.acceptsIdempotencyKey("POST", null)).isFalse();
    }
}
