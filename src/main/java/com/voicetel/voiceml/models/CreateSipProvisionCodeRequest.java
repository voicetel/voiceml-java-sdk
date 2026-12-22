package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Form body for {@code POST .../Credentials/{Sid}/ProvisionCodes}. {@code domain} is required and
 * accepts either a bare label or a full {@code <label>.vml.voice.tel} name.
 */
public final class CreateSipProvisionCodeRequest {

    private final String domain;

    private CreateSipProvisionCodeRequest(Builder b) {
        this.domain = b.domain;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> f = new LinkedHashMap<>();
        if (domain != null) f.put("Domain", domain);
        return f;
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String domain;

        public Builder domain(String s) { this.domain = s; return this; }

        public CreateSipProvisionCodeRequest build() { return new CreateSipProvisionCodeRequest(this); }
    }
}
