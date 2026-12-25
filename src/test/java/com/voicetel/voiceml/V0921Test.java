package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.exceptions.ApiException;
import com.voicetel.voiceml.exceptions.NotFoundException;
import com.voicetel.voiceml.models.VoiceV2RecordingConfiguration;
import com.voicetel.voiceml.models.VoiceV2RecordingConfigurationList;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Wire-level coverage for canonical 0.9.21 Voice v2 Recording Configurations CRUD. */
class V0921Test {

    private static final String ID = "voice_recordingconfiguration_01manqhpqnfa38k84en03gqd4b";
    private static final String ROOT = "/v2/Configurations/Recording";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static String payload() {
        return "{"
                + "\"account_sid\":\"AC00000000000000000000000000000000\","
                + "\"configuration\":{"
                + "\"callRecordingStatusCallback\":{\"events\":[\"completed\"],\"method\":\"POST\",\"url\":\"https://example.com/cb\"},"
                + "\"compositionPolicy\":{\"channels\":\"mono\",\"track\":null,\"trim\":\"do-not-trim\"},"
                + "\"conferenceRecordingStatusCallback\":null,"
                + "\"configurationType\":\"Recording\",\"features\":null,\"mediaTransformations\":null},"
                + "\"date_created\":\"2026-12-25T04:32:00Z\",\"date_updated\":\"2026-12-25T04:32:00Z\","
                + "\"description\":null,\"id\":\"" + ID + "\",\"unique_name\":\"my_cfg\""
                + "}";
    }

    private static Map<String, Object> configuration() {
        return Map.of("configurationType", "Recording", "compositionPolicy", Map.of("channels", "mono"));
    }

    @Test
    void createPostsJsonBodyToItemlessCollectionRoute() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, payload());

            VoiceV2RecordingConfiguration out = mock.client(0)
                    .voiceV2RecordingConfigurations().create(configuration(), "desc", "my_cfg");

            assertThat(out.getId()).isEqualTo(ID);
            assertThat(out.getConfiguration()).isNotNull();
            assertThat(out.getConfiguration().getCompositionPolicy().getChannels()).isEqualTo("mono");
            MockHttp.Req r = mock.only();
            assertThat(r.method).isEqualTo("POST");
            assertThat(r.rawPath).isEqualTo(ROOT);
            assertThat(r.rawQuery).isEmpty();
            assertThat(r.header("Content-Type")).contains("application/json");
            JsonNode body = MAPPER.readTree(r.body);
            assertThat(body.size()).isEqualTo(3);
            assertThat(body.get("configuration").path("configurationType").asText()).isEqualTo("Recording");
            assertThat(body.get("description").asText()).isEqualTo("desc");
            assertThat(body.get("unique_name").asText()).isEqualTo("my_cfg");
        }
    }

    @Test
    void fetchUsesExactItemRouteForIdAndUniqueName() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, payload());
            VoiceV2RecordingConfiguration a = mock.client(0).voiceV2RecordingConfigurations().fetch(ID);
            assertThat(a.getUniqueName()).isEqualTo("my_cfg");
            assertThat(mock.only().rawPath).isEqualTo(ROOT + "/" + ID);
        }
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, payload());
            mock.client(0).voiceV2RecordingConfigurations().fetch("my_cfg");
            assertThat(mock.only().rawPath).isEqualTo(ROOT + "/my_cfg");
        }
    }

    @Test
    void listSendsPageSizeAndPageTokenAndDecodesContentMeta() throws IOException {
        String page = "{\"content\":[" + payload() + "],\"meta\":{\"direct_token\":true,"
                + "\"list_key\":\"content\",\"next_token\":\"tok2\",\"page_size\":1,\"previous_token\":\"\"}}";
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, page);
            VoiceV2RecordingConfigurationList p = mock.client(0)
                    .voiceV2RecordingConfigurations().list(1, "tok 1");
            assertThat(p.getContent()).hasSize(1);
            assertThat(p.getContent().get(0).getId()).isEqualTo(ID);
            assertThat(p.getMeta().getNextToken()).isEqualTo("tok2");
            assertThat(p.getMeta().getPageSize()).isEqualTo(1);
            MockHttp.Req r = mock.only();
            assertThat(r.rawPath).isEqualTo(ROOT);
            String[] parts = r.rawQuery.split("&");
            assertThat(parts).hasSize(2);
            String decoded = URLDecoder.decode(r.rawQuery, StandardCharsets.UTF_8);
            assertThat(decoded).contains("pageSize=1").contains("pageToken=tok 1");
        }
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, page);
            mock.client(0).voiceV2RecordingConfigurations().list(null, null);
            assertThat(mock.only().rawQuery).isEmpty();
        }
    }

    @Test
    void updatePutsBodyAndDeleteSendsBodylessDelete() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, payload());
            mock.client(0).voiceV2RecordingConfigurations().update(ID, configuration(), null, null);
            MockHttp.Req r = mock.only();
            assertThat(r.method).isEqualTo("PUT");
            assertThat(r.rawPath).isEqualTo(ROOT + "/" + ID);
            JsonNode body;
            try {
                body = MAPPER.readTree(r.body);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
            assertThat(body.has("configuration")).isTrue();
            assertThat(body.has("description")).isFalse();
            assertThat(body.has("unique_name")).isFalse();
        }
        try (MockHttp mock = new MockHttp()) {
            mock.respond(204, null);
            mock.client(0).voiceV2RecordingConfigurations().delete(ID);
            MockHttp.Req r = mock.only();
            assertThat(r.method).isEqualTo("DELETE");
            assertThat(r.rawPath).isEqualTo(ROOT + "/" + ID);
            assertThat(r.body).isEmpty();
            assertThat(r.header("Content-Type")).isNull();
        }
    }

    @Test
    void unknownIdUsesCanonical46004Error() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(404, "{\"code\":46004,\"message\":\"Recording: Configuration not found in account\","
                    + "\"status\":404}");
            assertThatThrownBy(() -> mock.client(0).voiceV2RecordingConfigurations()
                    .fetch("voice_recordingconfiguration_missing"))
                    .isInstanceOf(NotFoundException.class)
                    .satisfies(e -> assertThat(((ApiException) e).getCode()).isEqualTo(46004));
        }
    }

    @Test
    void vendoredSpecHasAllFiveRecordingConfigurationOperations() throws IOException {
        JsonNode spec;
        try (InputStream in = V0921Test.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            assertThat(in).isNotNull();
            spec = MAPPER.readTree(in);
        }
        assertThat(spec.path("info").path("version").asText()).isEqualTo("0.9.21");
        JsonNode col = spec.path("paths").path(ROOT);
        JsonNode item = spec.path("paths").path(ROOT + "/{IdOrUniqueName}");
        assertThat(col.path("get").path("operationId").asText()).isEqualTo("voice.v2.recordingConfigurations.list");
        assertThat(col.path("post").path("operationId").asText()).isEqualTo("voice.v2.recordingConfigurations.create");
        assertThat(item.path("get").path("operationId").asText()).isEqualTo("voice.v2.recordingConfigurations.fetch");
        assertThat(item.path("put").path("operationId").asText()).isEqualTo("voice.v2.recordingConfigurations.update");
        assertThat(item.path("delete").path("operationId").asText()).isEqualTo("voice.v2.recordingConfigurations.delete");
    }
}
