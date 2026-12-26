package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Form body for {@code POST /SIP/Domains/{DomainSid}/MessageWaiting/{Username}.json}: whole
 * numbers 0-99999; name at least one count (an unnamed one keeps its stored value).
 */
public final class UpdateSipMessageWaitingRequest {

    private final Integer newMessages;
    private final Integer oldMessages;

    private UpdateSipMessageWaitingRequest(Builder b) {
        this.newMessages = b.newMessages;
        this.oldMessages = b.oldMessages;
    }

    /** @return the form fields, keyed by wire name; unset values are omitted */
    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (newMessages != null) form.put("NewMessages", newMessages);
        if (oldMessages != null) form.put("OldMessages", oldMessages);
        return form;
    }

    public Integer getNewMessages() { return newMessages; }
    public Integer getOldMessages() { return oldMessages; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private Integer newMessages;
        private Integer oldMessages;

        /** @param v new voicemail count, 0-99999 */
        public Builder newMessages(Integer v) { this.newMessages = v; return this; }

        /** @param v old voicemail count, 0-99999 */
        public Builder oldMessages(Integer v) { this.oldMessages = v; return this; }

        public UpdateSipMessageWaitingRequest build() { return new UpdateSipMessageWaitingRequest(this); }
    }
}
