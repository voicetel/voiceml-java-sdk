package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.exceptions.ApiException;
import com.voicetel.voiceml.exceptions.NotFoundException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Wire-level coverage for the canonical 0.9.20 provisioning-code revocation operation. */
class V0920Test {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String CL_SID = "CL" + "2".repeat(32);
    private static final String CR_SID = "CR" + "3".repeat(32);
    private static final String PG_SID = "PG" + "7".repeat(32);
    private static final String PATH = "/2010-04-01/Accounts/" + ACCOUNT + "/SIP/CredentialLists/"
            + CL_SID + "/Credentials/" + CR_SID + "/ProvisionCodes/" + PG_SID + ".json";
    private static final String TEMPLATE_PATH = "/2010-04-01/Accounts/{AccountSid}/SIP/CredentialLists/"
            + "{CredentialListSid}/Credentials/{Sid}/ProvisionCodes/{ProvisionCodeSid}.json";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void provisionCodeDeleteUsesExactBodylessDelete() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(204, null);

            mock.client(0).sip().credentialLists().deleteProvisionCode(CL_SID, CR_SID, PG_SID);

            MockHttp.Req request = mock.only();
            assertThat(request.method + " " + request.rawPath).isEqualTo("DELETE " + PATH);
            assertThat(request.rawQuery).isEmpty();
            assertThat(request.body).isEmpty();
            assertThat(request.header("Content-Type")).isNull();
        }
    }

    @Test
    void provisionCodeDeleteUsesCanonicalNotFoundError() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(404, "{\"code\":20404,\"message\":\"Not Found\","
                    + "\"more_info\":\"https://example.com/errors/20404\",\"status\":404}");

            assertThatThrownBy(() -> mock.client(0).sip().credentialLists()
                    .deleteProvisionCode(CL_SID, CR_SID, PG_SID))
                    .isInstanceOf(NotFoundException.class)
                    .satisfies(e -> {
                        ApiException api = (ApiException) e;
                        assertThat(api.getStatusCode()).isEqualTo(404);
                        assertThat(api.getCode()).isEqualTo(20404);
                        assertThat(api.getMoreInfo()).isEqualTo("https://example.com/errors/20404");
                    });
            assertThat(mock.only().body).isEmpty();
        }
    }

    @Test
    void vendoredSpecDeclaresProvisionCodeDelete() throws IOException {
        JsonNode spec;
        try (InputStream in = V0920Test.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            assertThat(in).as("vendored OpenAPI resource").isNotNull();
            spec = MAPPER.readTree(in);
        }

        assertThat(spec.path("info").path("version").asText()).isEqualTo("0.9.20");
        JsonNode operation = spec.path("paths").path(TEMPLATE_PATH).path("delete");
        assertThat(operation.path("operationId").asText())
                .isEqualTo("sip_credentials.provision_codes.delete");
        assertThat(operation.has("requestBody")).isFalse();
        assertThat(operation.path("tags")).extracting(JsonNode::asText)
                .containsExactly("Api20100401SipCredential");
        assertThat(operation.path("responses").path("204").path("description").asText())
                .isEqualTo("Provisioning activation code revoked.");
        assertThat(operation.path("responses").path("404").path("$ref").asText())
                .isEqualTo("#/components/responses/NotFound");
        assertThat(spec.path("paths").path(TEMPLATE_PATH).path("parameters"))
                .extracting(p -> p.path("$ref").asText())
                .containsExactlyElementsOf(List.of(
                        "#/components/parameters/AccountSid",
                        "#/components/parameters/SipParentCredentialListSid",
                        "#/components/parameters/SipCredentialSid",
                        "#/components/parameters/SipProvisionCodeSid"));
        JsonNode parameter = spec.path("components").path("parameters").path("SipProvisionCodeSid");
        assertThat(parameter.path("name").asText()).isEqualTo("ProvisionCodeSid");
        assertThat(parameter.path("in").asText()).isEqualTo("path");
        assertThat(parameter.path("required").asBoolean()).isTrue();
        assertThat(parameter.path("schema").path("pattern").asText()).isEqualTo("^PG[0-9a-f]{32}$");
    }
}
