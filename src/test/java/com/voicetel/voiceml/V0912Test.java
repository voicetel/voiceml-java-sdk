package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.models.VoiceV1ExportDay;
import com.voicetel.voiceml.models.VoiceV1ExportDayList;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

/** Wire-level coverage for the canonical 0.9.12 Archived Calls and Calls Day operations. */
class V0912Test {

    private static final String CALL_SID = "CA0123456789abcdef0123456789abcdef";
    private static final String ARCHIVE_PATH = "/v1/Archives/2026-12-21/Calls/" + CALL_SID;
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void archivedCallDeleteUsesTheExactWirePath() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(204, "");
            VoicemlClient client = mock.client(0);
            client.voiceV1().archivedCalls().delete("2026-12-21", CALL_SID);
            client.voiceV1().archivedCalls().delete(LocalDate.of(2026, 12, 21), CALL_SID);

            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath)
                    .containsExactly("DELETE " + ARCHIVE_PATH, "DELETE " + ARCHIVE_PATH);
            for (MockHttp.Req request : mock.requests) {
                assertThat(request.rawQuery).isEmpty();
                assertThat(request.body).isEmpty();
            }
        }
    }

    @Test
    void exportDaysListDecodesMetadataAndUsesTheExactWirePath() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"days\":[{\"create_date\":\"2026-12-21T00:00:00Z\","
                    + "\"day\":\"2026-12-21\",\"friendly_name\":\"calls\","
                    + "\"redirect_to\":\"https://storage.example/day.gz\","
                    + "\"resource_type\":\"calls\",\"size\":123}],"
                    + "\"meta\":{\"page\":0,\"page_size\":50,\"key\":\"days\"}}");

            VoiceV1ExportDayList page = mock.client(0).voiceV1().exportDays().list();
            MockHttp.Req request = mock.only();
            assertThat(request.method + " " + request.rawPath)
                    .isEqualTo("GET /v1/Exports/Calls/Days");
            assertThat(request.rawQuery).isEmpty();
            assertThat(page.getDays()).hasSize(1);
            VoiceV1ExportDay day = page.getDays().get(0);
            assertThat(day.getCreateDate()).isEqualTo("2026-12-21T00:00:00Z");
            assertThat(day.getDay()).isEqualTo("2026-12-21");
            assertThat(day.getFriendlyName()).isEqualTo("calls");
            assertThat(day.getRedirectTo()).isEqualTo("https://storage.example/day.gz");
            assertThat(day.getResourceType()).isEqualTo("calls");
            assertThat(day.getSize()).isEqualTo(123L);
            assertThat(page.getMeta().getKey()).isEqualTo("days");
        }
    }

    @Test
    void exportDayFetchFollowsPresignedRedirectsWithoutAuth() throws IOException {
        try (MockHttp api = new MockHttp(); MockHttp storage = new MockHttp()) {
            String location = storage.url() + "/exports/calls/2026-12-21.jsonl.gz";
            api.respond(new MockHttp.Resp(302, null).header("Location", location))
                    .respond(new MockHttp.Resp(302, null).header("Location", location));
            storage.respond(new MockHttp.Resp(200, "day-one").header("Content-Type", "application/gzip"))
                    .respond(new MockHttp.Resp(200, "day-two").header("Content-Type", "application/gzip"));
            VoicemlClient client = api.client(0);

            Transport.BinaryResponse first = client.voiceV1().exportDays().fetch("2026-12-21");
            Transport.BinaryResponse second = client.voiceV1().exportDays()
                    .fetch(LocalDate.of(2026, 12, 21));

            assertThat(new String(first.getContent(), StandardCharsets.UTF_8)).isEqualTo("day-one");
            assertThat(new String(second.getContent(), StandardCharsets.UTF_8)).isEqualTo("day-two");
            assertThat(api.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "GET /v1/Exports/Calls/Days/2026-12-21",
                    "GET /v1/Exports/Calls/Days/2026-12-21");
            assertThat(storage.requests).hasSize(2);
            for (MockHttp.Req request : storage.requests) {
                assertThat(request.header("Authorization")).isNull();
                assertThat(request.rawPath).isEqualTo("/exports/calls/2026-12-21.jsonl.gz");
            }
        }
    }

    @Test
    void vendoredSpecDeclaresArchivedCallAndExportDayOperations() throws IOException {
        JsonNode spec;
        try (InputStream in = V0912Test.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            assertThat(in).as("vendored OpenAPI resource").isNotNull();
            spec = MAPPER.readTree(in);
        }

        assertThat(spec.path("info").path("version").asText()).isEqualTo("0.9.16");
        JsonNode delete = spec.path("paths").path("/v1/Archives/{Date}/Calls/{Sid}").path("delete");
        assertThat(delete.path("operationId").asText()).isEqualTo("voice.v1.archives.delete");
        assertThat(delete.path("tags")).extracting(JsonNode::asText).containsExactly("VoiceV1ArchivedCall");
        assertThat(delete.path("responses").has("204")).isTrue();

        JsonNode list = spec.path("paths").path("/v1/Exports/Calls/Days").path("get");
        assertThat(list.path("operationId").asText()).isEqualTo("voice.v1.exportDays.list");
        assertThat(list.path("tags")).extracting(JsonNode::asText).containsExactly("VoiceV1ExportDay");
        JsonNode fetch = spec.path("paths").path("/v1/Exports/Calls/Days/{Day}").path("get");
        assertThat(fetch.path("operationId").asText()).isEqualTo("voice.v1.exportDays.fetch");
        assertThat(fetch.path("responses").has("302")).isTrue();
        assertThat(spec.path("components").path("schemas").path("VoiceV1ExportDay")
                .path("properties").has("create_date")).isTrue();
        assertThat(spec.path("components").path("schemas").path("VoiceV1ExportDayList")
                .path("properties").has("days")).isTrue();

        JsonNode archivedGroup = null;
        for (JsonNode group : spec.path("x-tagGroups")) {
            if ("Voice v1 — Archived Calls".equals(group.path("name").asText())) {
                archivedGroup = group;
            }
        }
        assertThat(archivedGroup).as("Archived Calls tag group").isNotNull();
        assertThat(archivedGroup.path("tags")).extracting(JsonNode::asText)
                .containsExactly("VoiceV1ArchivedCall", "VoiceV1ExportDay");
    }
}
