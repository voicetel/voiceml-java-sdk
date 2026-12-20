package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Form body for {@code POST /SIP/Domains/{DomainSid}/Recording}. Both fields are optional. */
public final class UpdateSipDomainRecordingRequest {

    private final String mode;
    private final String trim;

    private UpdateSipDomainRecordingRequest(Builder b) {
        this.mode = b.mode;
        this.trim = b.trim;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (mode != null) form.put("Mode", mode);
        if (trim != null) form.put("Trim", trim);
        return form;
    }

    public String getMode() { return mode; }
    public String getTrim() { return trim; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String mode;
        private String trim;

        /** @param v recording mode, such as {@code do-not-record} or {@code record-from-answer-dual} */
        public Builder mode(String v) { this.mode = v; return this; }

        /** @param v {@code trim-silence} or {@code do-not-trim} */
        public Builder trim(String v) { this.trim = v; return this; }

        public UpdateSipDomainRecordingRequest build() { return new UpdateSipDomainRecordingRequest(this); }
    }
}
