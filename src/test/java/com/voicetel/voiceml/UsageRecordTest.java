package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.models.ListUsageRecordsParams;
import com.voicetel.voiceml.models.UsageRecord;
import com.voicetel.voiceml.models.UsageRecordList;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Contract and wire coverage for the open Usage category shape in canonical 0.9.8. */
class UsageRecordTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String A = "/2010-04-01/Accounts/" + ACCOUNT;

    @Test
    void canonicalCategorySchemasAreOpenStrings() throws IOException {
        JsonNode spec;
        try (InputStream in = UsageRecordTest.class.getResourceAsStream("/spec/voiceml-openapi.json")) {
            assertThat(in).as("vendored OpenAPI resource").isNotNull();
            spec = MAPPER.readTree(in);
        }

        assertThat(spec.path("info").path("version").asText()).isEqualTo("0.9.21");
        JsonNode category = spec.path("components").path("schemas").path("UsageRecord")
                .path("properties").path("category");
        assertThat(category.path("type").toString()).isEqualTo("[\"string\",\"null\"]");
        assertThat(category.has("enum")).as("UsageRecord.category enum").isFalse();

        List<JsonNode> categoryParams = new ArrayList<>();
        for (Map.Entry<String, JsonNode> path : spec.path("paths").properties()) {
            if (!path.getKey().contains("/Usage/Records")) {
                continue;
            }
            addCategoryParams(path.getValue().path("parameters"), categoryParams);
            addCategoryParams(path.getValue().path("get").path("parameters"), categoryParams);
        }
        assertThat(categoryParams).as("Usage Category query parameters").hasSize(9);
        for (JsonNode parameter : categoryParams) {
            assertThat(parameter.path("schema").path("type").asText())
                    .as("Category schema type").isEqualTo("string");
            assertThat(parameter.path("schema").has("enum"))
                    .as("Category schema enum").isFalse();
        }
    }

    private static void addCategoryParams(JsonNode parameters, List<JsonNode> out) {
        if (!parameters.isArray()) {
            return;
        }
        for (JsonNode parameter : parameters) {
            if (parameter.path("name").asText().equals("Category")
                    && parameter.path("in").asText().equals("query")) {
                out.add(parameter);
            }
        }
    }

    @Test
    void usageRecordPreservesOpenAndNullCategoryValues() throws IOException {
        for (String category : new String[] {"calleridlookups", "sms-inbound-shortcode", "future-category"}) {
            UsageRecord record = MAPPER.readValue("{\"category\":\"" + category + "\"}", UsageRecord.class);
            assertThat(record.getCategory()).isEqualTo(category);
        }
        UsageRecord nullRecord = MAPPER.readValue("{\"category\":null}", UsageRecord.class);
        assertThat(nullRecord.getCategory()).isNull();
    }

    @Test
    void listUsageRecordsParamsEmitsOpenCategoryValues() {
        for (String category : new String[] {"calleridlookups", "sms-inbound-shortcode", "future-category"}) {
            Map<String, Object> query = ListUsageRecordsParams.builder().category(category).build().toQuery();
            assertThat(query).containsEntry("Category", category);
        }
        assertThat(ListUsageRecordsParams.builder().build().toQuery()).doesNotContainKey("Category");
    }

    @Test
    void usageWireRequestsAndResponsesPreserveOpenCategories() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"usage_records\":[{\"category\":\"calleridlookups\"}]}")
                    .respond(200, "{\"usage_records\":[{\"category\":\"sms-inbound-shortcode\"}]}");
            VoicemlClient client = mock.client(0);

            UsageRecordList root = client.usageRecords().list(
                    ListUsageRecordsParams.builder().category("calleridlookups").build());
            UsageRecordList allTime = client.usageRecords().listAllTime(
                    ListUsageRecordsParams.builder().category("sms-inbound-shortcode").build());

            assertThat(root.getUsageRecords().get(0).getCategory()).isEqualTo("calleridlookups");
            assertThat(allTime.getUsageRecords().get(0).getCategory()).isEqualTo("sms-inbound-shortcode");
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "GET " + A + "/Usage/Records.json",
                    "GET " + A + "/Usage/Records/AllTime.json");
            assertThat(mock.requests).extracting(r -> r.rawQuery).containsExactly(
                    "Category=calleridlookups", "Category=sms-inbound-shortcode");
        }
    }
}
