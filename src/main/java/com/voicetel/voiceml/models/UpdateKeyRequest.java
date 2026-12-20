package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Form body for {@code POST /Keys/{Sid}}. */
public final class UpdateKeyRequest {

    private final String friendlyName;

    private UpdateKeyRequest(Builder b) {
        this.friendlyName = b.friendlyName;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (friendlyName != null) form.put("FriendlyName", friendlyName);
        return form;
    }

    public String getFriendlyName() { return friendlyName; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String friendlyName;

        public Builder friendlyName(String v) { this.friendlyName = v; return this; }

        public UpdateKeyRequest build() { return new UpdateKeyRequest(this); }
    }
}
