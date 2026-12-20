package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsCountryBulkUpdate;

import java.util.Map;

/** Atomic bulk updates for {@code /v1/DialingPermissions/BulkCountryUpdates}. */
public final class VoiceV1DialingPermissionsBulkCountryUpdatesResource extends BaseResource {

    public VoiceV1DialingPermissionsBulkCountryUpdatesResource(Transport transport) {
        super(transport);
    }

    public VoiceV1DialingPermissionsCountryBulkUpdate create(
            CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(
                transport.request("POST", "/v1/DialingPermissions/BulkCountryUpdates", null, form),
                VoiceV1DialingPermissionsCountryBulkUpdate.class);
    }
}
