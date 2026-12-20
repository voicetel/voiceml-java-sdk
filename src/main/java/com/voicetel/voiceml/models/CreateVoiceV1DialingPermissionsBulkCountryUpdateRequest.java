package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Form body for {@code POST /v1/DialingPermissions/BulkCountryUpdates}. The required
 * {@code UpdateRequest} value is the stringified JSON array of country changes.
 */
public final class CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest {

    private final String updateRequest;

    private CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest(Builder b) {
        this.updateRequest = b.updateRequest;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (updateRequest != null) form.put("UpdateRequest", updateRequest);
        return form;
    }

    public String getUpdateRequest() { return updateRequest; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String updateRequest;

        public Builder updateRequest(String v) { this.updateRequest = v; return this; }

        public CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest build() {
            return new CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest(this);
        }
    }
}
