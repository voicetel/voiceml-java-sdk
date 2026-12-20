package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Form body for {@code POST /Conferences/{Sid}}: end the conference ({@code Status=completed})
 * and/or play an announcement to it. Every field is optional; unset fields are omitted.
 */
public final class UpdateConferenceRequest {

    private final String status;
    private final String announceUrl;
    private final String announceMethod;

    private UpdateConferenceRequest(Builder b) {
        this.status = b.status;
        this.announceUrl = b.announceUrl;
        this.announceMethod = b.announceMethod;
    }

    /** @return the form fields, keyed by wire name; unset values are omitted */
    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (status != null) form.put("Status", status);
        if (announceUrl != null) form.put("AnnounceUrl", announceUrl);
        if (announceMethod != null) form.put("AnnounceMethod", announceMethod);
        return form;
    }

    /** @return the {@code Status} value, or {@code null} when unset */
    public String getStatus() {
        return status;
    }

    /** @return the {@code AnnounceUrl} value, or {@code null} when unset */
    public String getAnnounceUrl() {
        return announceUrl;
    }

    /** @return the {@code AnnounceMethod} value, or {@code null} when unset */
    public String getAnnounceMethod() {
        return announceMethod;
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link UpdateConferenceRequest}. */
    public static final class Builder {
        private String status;
        private String announceUrl;
        private String announceMethod;

        /** Create an empty builder; prefer {@link UpdateConferenceRequest#builder()}. */
        public Builder() {
            // all fields start unset
        }

        /**
         * @param v {@code Status}: only {@code completed}, which ends the conference
         * @return this builder
         */
        public Builder status(String v) {
            this.status = v;
            return this;
        }

        /**
         * @param v {@code AnnounceUrl}: played (audio) or run (TwiML with Play, Say, Pause or
         *     Redirect) to the whole conference
         * @return this builder
         */
        public Builder announceUrl(String v) {
            this.announceUrl = v;
            return this;
        }

        /**
         * @param v {@code AnnounceMethod}: one of {@code GET}, {@code POST}
         * @return this builder
         */
        public Builder announceMethod(String v) {
            this.announceMethod = v;
            return this;
        }

        /** @return the request */
        public UpdateConferenceRequest build() {
            return new UpdateConferenceRequest(this);
        }
    }
}
