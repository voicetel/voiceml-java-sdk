package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.exceptions.ApiException;
import com.voicetel.voiceml.exceptions.NotFoundException;
import com.voicetel.voiceml.models.SipMessageWaiting;
import com.voicetel.voiceml.models.UpdateSipMessageWaitingRequest;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Wire-level coverage for canonical 0.9.22 SIP Domain MessageWaiting. */
class V0922Test {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String DOMAIN_SID = "SD" + "1".repeat(32);
    private static final String USERNAME = "alice.1";
    private static final String PATH = "/2010-04-01/Accounts/" + ACCOUNT + "/SIP/Domains/" + DOMAIN_SID
            + "/MessageWaiting/" + USERNAME + ".json";
    private static final String TEMPLATE_PATH = "/2010-04-01/Accounts/{AccountSid}/SIP/Domains/"
            + "{DomainSid}/MessageWaiting/{Username}.json";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static String payload() {
        return "{\"account_sid\":\"" + ACCOUNT + "\",\"domain_sid\":\"" + DOMAIN_SID + "\","
                + "\"username\":\"" + USERNAME + "\",\"new_messages\":3,\"old_messages\":1,"
                + "\"messages_waiting\":true,\"date_updated\":\"Sat, 26 Dec 2026 12:00:00 +0000\","
                + "\"uri\":\"" + PATH + "\"}";
    }

    @Test
    void fetchDecodesCountsAndUsesExactRoute() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, payload());

            SipMessageWaiting counts = mock.client(0).sip().domains().fetchMessageWaiting(DOMAIN_SID, USERNAME);

            assertThat(counts.getAccountSid()).isEqualTo(ACCOUNT);
            assertThat(counts.getDomainSid()).isEqualTo(DOMAIN_SID);
            assertThat(counts.getUsername()).isEqualTo(USERNAME);
            assertThat(counts.getNewMessages()).isEqualTo(3);
            assertThat(counts.getOldMessages()).isEqualTo(1);
            assertThat(counts.getMessagesWaiting()).isTrue();
            assertThat(counts.getDateUpdated()).isEqualTo("Sat, 26 Dec 2026 12:00:00 +0000");
            assertThat(counts.getUri()).isEqualTo(PATH);
            MockHttp.Req request = mock.only();
            assertThat(request.method + " " + request.rawPath).isEqualTo("GET " + PATH);
            assertThat(request.rawQuery).isEmpty();
            assertThat(request.body).isEmpty();
        }
    }

    @Test
    void updatePostsTypedFormOmitsUnsetFieldsAndSkipsIdempotencyKey() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, payload()).respond(200, payload());

            VoicemlClient keyed = mock.client(0).withIdempotencyKey("not-declared-here");
            UpdateSipMessageWaitingRequest request = UpdateSipMessageWaitingRequest.builder()
                    .newMessages(3).oldMessages(1).build();
            SipMessageWaiting created = keyed.sip().domains().updateMessageWaiting(DOMAIN_SID, USERNAME, request);
            SipMessageWaiting updated = keyed.sip().domains().updateMessageWaiting(DOMAIN_SID, USERNAME,
                    UpdateSipMessageWaitingRequest.builder().oldMessages(0).build());

            assertThat(request.getNewMessages()).isEqualTo(3);
            assertThat(request.getOldMessages()).isEqualTo(1);
            assertThat(created.getNewMessages()).isEqualTo(3);
            assertThat(updated.getMessagesWaiting()).isTrue();
            assertThat(mock.requests).hasSize(2);
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath)
                    .containsExactly("POST " + PATH, "POST " + PATH);
            assertThat(mock.requests.get(0).header("Content-Type"))
                    .startsWith("application/x-www-form-urlencoded");
            assertThat(mock.requests.get(0).body).isEqualTo("NewMessages=3&OldMessages=1");
            assertThat(mock.requests.get(1).body).isEqualTo("OldMessages=0");
            assertThat(mock.requests).allSatisfy(r -> assertThat(r.header("Idempotency-Key")).isNull());
        }
    }

    @Test
    void deleteSendsBodylessDeleteAndUsernameIsPercentEncoded() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(204, null);

            mock.client(0).sip().domains().deleteMessageWaiting(DOMAIN_SID, "alice+1");

            MockHttp.Req request = mock.only();
            assertThat(request.method).isEqualTo("DELETE");
            assertThat(request.rawPath).isEqualTo("/2010-04-01/Accounts/" + ACCOUNT + "/SIP/Domains/"
                    + DOMAIN_SID + "/MessageWaiting/alice%2B1.json");
            assertThat(request.body).isEmpty();
            assertThat(request.header("Content-Type")).isNull();
        }
    }

    @Test
    void unknownUserUsesCanonicalNotFoundError() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(404, "{\"code\":20404,\"message\":\"Not Found\","
                    + "\"more_info\":\"https://example.com/errors/20404\",\"status\":404}");

            assertThatThrownBy(() -> mock.client(0).sip().domains().fetchMessageWaiting(DOMAIN_SID, USERNAME))
                    .isInstanceOf(NotFoundException.class)
                    .satisfies(e -> {
                        ApiException api = (ApiException) e;
                        assertThat(api.getStatusCode()).isEqualTo(404);
                        assertThat(api.getCode()).isEqualTo(20404);
                    });
        }
    }

    @Test
    void vendoredSpecDeclaresMessageWaitingOperationsAndModel() throws IOException {
        JsonNode spec;
        try (InputStream in = V0922Test.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            assertThat(in).as("vendored OpenAPI resource").isNotNull();
            spec = MAPPER.readTree(in);
        }

        assertThat(spec.path("info").path("version").asText()).isEqualTo("0.9.24");
        JsonNode path = spec.path("paths").path(TEMPLATE_PATH);
        assertThat(path.path("get").path("operationId").asText()).isEqualTo("sip_message_waiting.fetch");
        assertThat(path.path("post").path("operationId").asText()).isEqualTo("sip_message_waiting.update");
        assertThat(path.path("delete").path("operationId").asText()).isEqualTo("sip_message_waiting.delete");
        assertThat(path.path("post").path("requestBody").path("content")
                .path("application/x-www-form-urlencoded").path("schema").path("properties")
                .properties()).extracting(java.util.Map.Entry::getKey)
                .containsExactly("NewMessages", "OldMessages");
        JsonNode model = spec.path("components").path("schemas").path("SipMessageWaiting");
        assertThat(model.path("required")).extracting(JsonNode::asText)
                .containsExactly("account_sid", "domain_sid", "username", "new_messages",
                        "old_messages", "messages_waiting", "date_updated", "uri");
        assertThat(spec.path("components").path("schemas").path("SipMessageWaiting")
                .path("properties").properties()).extracting(java.util.Map.Entry::getKey)
                .containsExactlyInAnyOrderElementsOf(List.of("account_sid", "domain_sid", "username",
                        "new_messages", "old_messages", "messages_waiting", "date_updated", "uri"));
        assertThat(path.path("post").has("parameters")).isFalse();
    }
}
