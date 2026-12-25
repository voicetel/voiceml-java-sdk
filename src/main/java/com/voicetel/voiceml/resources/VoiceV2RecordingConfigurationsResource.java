package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.VoiceV2RecordingConfiguration;
import com.voicetel.voiceml.models.VoiceV2RecordingConfigurationList;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Voice v2 Recording Configurations at {@code /v2/Configurations/Recording} and
 * {@code /v2/Configurations/Recording/{IdOrUniqueName}} on the default host.
 *
 * <p>Requests use {@code application/json} bodies with no {@code .json} suffix and
 * HTTP Basic auth. The account is resolved from Basic credentials.
 */
public final class VoiceV2RecordingConfigurationsResource {

    private final Transport transport;

    /**
     * Creates the resource over an authenticated transport.
     *
     * @param transport the transport to send requests through
     */
    public VoiceV2RecordingConfigurationsResource(Transport transport) {
        this.transport = transport;
    }

    private static String root(String... parts) {
        StringBuilder sb = new StringBuilder("/v2/Configurations/Recording");
        for (String p : parts) {
            sb.append('/').append(BaseResource.seg(p));
        }
        return sb.toString();
    }

    private static Map<String, Object> body(Map<String, Object> configuration, String description,
                                            String uniqueName) {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("configuration", configuration != null ? configuration : new LinkedHashMap<String, Object>());
        if (description != null) {
            out.put("description", description);
        }
        if (uniqueName != null) {
            out.put("unique_name", uniqueName);
        }
        return out;
    }

    /**
     * Creates a Recording Configuration ({@code POST} returning 201).
     *
     * @param configuration the configuration object ({@code configurationType} Recording and settings)
     * @param description optional description, or null to omit
     * @param uniqueName optional unique name, or null to omit
     * @return the created configuration resource
     */
    public VoiceV2RecordingConfiguration create(Map<String, Object> configuration, String description,
                                                String uniqueName) {
        return decode(transport.requestJson("POST", root(), null, body(configuration, description, uniqueName)),
                VoiceV2RecordingConfiguration.class);
    }

    /**
     * Fetches a Recording Configuration by id or unique name ({@code GET} returning 200).
     *
     * @param idOrUniqueName configuration id ({@code voice_recordingconfiguration_…}) or unique name
     * @return the configuration resource
     */
    public VoiceV2RecordingConfiguration fetch(String idOrUniqueName) {
        return decode(transport.requestJson("GET", root(idOrUniqueName), null, null),
                VoiceV2RecordingConfiguration.class);
    }

    /**
     * Lists Recording Configurations oldest first ({@code GET} returning 200, content/meta envelope).
     *
     * @param pageSize page size (1 to 1000), or null for server default
     * @param pageToken opaque page token from a previous page, or null for the first page
     * @return one page of configurations and its meta
     */
    public VoiceV2RecordingConfigurationList list(Integer pageSize, String pageToken) {
        Map<String, Object> query = new LinkedHashMap<>();
        if (pageSize != null) {
            query.put("pageSize", pageSize);
        }
        if (pageToken != null) {
            query.put("pageToken", pageToken);
        }
        return decode(transport.requestJson("GET", root(), query.isEmpty() ? null : query, null),
                VoiceV2RecordingConfigurationList.class);
    }

    /**
     * Full-replaces a Recording Configuration by id ({@code PUT} returning 200).
     *
     * <p>Updates require the configuration id; a unique name is refused with 46007.
     *
     * @param id configuration id
     * @param configuration the full replacement configuration object
     * @param description new description, or null to set null
     * @param uniqueName new unique name, or null to set null
     * @return the updated configuration resource
     */
    public VoiceV2RecordingConfiguration update(String id, Map<String, Object> configuration,
                                                String description, String uniqueName) {
        return decode(transport.requestJson("PUT", root(id), null, body(configuration, description, uniqueName)),
                VoiceV2RecordingConfiguration.class);
    }

    /**
     * Deletes a Recording Configuration by id ({@code DELETE} returning 204).
     *
     * <p>Deletes by unique name are refused with 46007; unknown ids answer 46004.
     *
     * @param id configuration id
     */
    public void delete(String id) {
        transport.request("DELETE", root(id), null, null);
    }

    private <T> T decode(com.fasterxml.jackson.databind.JsonNode node, Class<T> type) {
        return transport.decode(node, type);
    }
}
