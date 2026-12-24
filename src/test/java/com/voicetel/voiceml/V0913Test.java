package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.models.CreateSipProvisionCodeRequest;
import com.voicetel.voiceml.models.SipProvisionCode;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;

import static org.assertj.core.api.Assertions.assertThat;

/** Wire-level coverage for the canonical 0.9.13 SIP Credential provisioning operation. */
class V0913Test {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String CL_SID = "CL" + "2".repeat(32);
    private static final String CR_SID = "CR" + "3".repeat(32);
    private static final String PATH = "/2010-04-01/Accounts/" + ACCOUNT + "/SIP/CredentialLists/"
            + CL_SID + "/Credentials/" + CR_SID + "/ProvisionCodes.json";
    private static final String TEMPLATE_PATH = "/2010-04-01/Accounts/{AccountSid}/SIP/CredentialLists/"
            + "{CredentialListSid}/Credentials/{Sid}/ProvisionCodes.json";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void provisionCodeUsesExactFormAndDecodesCreatedResponse() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            String body = "{\"sid\":\"PG77777777777777777777777777777777\","
                    + "\"code\":\"AB23-CDEF\",\"expires_at\":\"2027-01-21T10:00:00Z\"}";
            mock.respond(201, body).respond(201, body);
            VoicemlClient client = mock.client(0);

            SipProvisionCode code = client.withIdempotencyKey("mint-1").sip().credentialLists()
                    .createProvisionCode(CL_SID, CR_SID,
                            CreateSipProvisionCodeRequest.builder().domain("acme").build());
            SipProvisionCode fullDomain = client.sip().credentialLists().createProvisionCode(CL_SID, CR_SID,
                    CreateSipProvisionCodeRequest.builder().domain("acme.vml.voice.tel").build());

            assertThat(code.getSid()).isEqualTo("PG77777777777777777777777777777777");
            assertThat(code.getCode()).isEqualTo("AB23-CDEF");
            assertThat(code.getExpiresAt()).isEqualTo("2027-01-21T10:00:00Z");
            assertThat(fullDomain.getCode()).isEqualTo("AB23-CDEF");
            assertThat(mock.requests).hasSize(2);
            for (MockHttp.Req request : mock.requests) {
                assertThat(request.method + " " + request.rawPath).isEqualTo("POST " + PATH);
                assertThat(request.rawQuery).isEmpty();
                assertThat(request.header("Content-Type")).isEqualTo("application/x-www-form-urlencoded");
            }
            WireAssert.exactPairs(mock.requests.get(0).body, "Domain=acme");
            WireAssert.exactPairs(mock.requests.get(1).body, "Domain=acme.vml.voice.tel");
            assertThat(mock.requests.get(0).header("Idempotency-Key")).isEqualTo("mint-1");
            assertThat(mock.requests.get(1).header("Idempotency-Key")).isNull();
        }
    }

    @Test
    void vendoredSpecDeclaresProvisionCodeOperationAndModel() throws IOException {
        JsonNode spec;
        try (InputStream in = V0913Test.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            assertThat(in).as("vendored OpenAPI resource").isNotNull();
            spec = MAPPER.readTree(in);
        }

        assertThat(spec.path("info").path("version").asText()).isEqualTo("0.9.20");
        JsonNode operation = spec.path("paths").path(TEMPLATE_PATH).path("post");
        assertThat(operation.path("operationId").asText())
                .isEqualTo("sip_credentials.provision_codes.create");
        assertThat(operation.path("requestBody").path("required").asBoolean()).isTrue();
        assertThat(operation.path("requestBody").path("content")
                .path("application/x-www-form-urlencoded").path("schema").path("properties").has("Domain"))
                .isTrue();
        assertThat(operation.path("parameters").get(0).path("$ref").asText())
                .isEqualTo("#/components/parameters/IdempotencyKey");
        assertThat(operation.path("responses").path("201").path("content").path("application/json")
                .path("schema").path("$ref").asText()).isEqualTo("#/components/schemas/SipProvisionCode");

        JsonNode model = spec.path("components").path("schemas").path("SipProvisionCode");
        assertThat(model.path("required")).extracting(JsonNode::asText)
                .containsExactlyInAnyOrder("sid", "code", "expires_at");
        assertThat(model.path("properties").path("expires_at").path("format").asText())
                .isEqualTo("date-time");
        assertThat(model.path("properties").path("sid").path("pattern").asText())
                .isEqualTo("^PG[0-9a-f]{32}$");
        assertThat(model.path("properties").path("code").path("pattern").asText())
                .isEqualTo("^[A-HJ-NP-Z2-9]{4}-[A-HJ-NP-Z2-9]{4}$");
    }
}
