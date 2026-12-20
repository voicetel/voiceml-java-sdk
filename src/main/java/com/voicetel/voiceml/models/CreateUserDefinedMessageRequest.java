package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Form body for {@code POST /Calls/{CallSid}/UserDefinedMessages}. */
public final class CreateUserDefinedMessageRequest {

    private final String content;
    private final String idempotencyKey;

    private CreateUserDefinedMessageRequest(Builder b) {
        this.content = b.content;
        this.idempotencyKey = b.idempotencyKey;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (content != null) form.put("Content", content);
        if (idempotencyKey != null) form.put("IdempotencyKey", idempotencyKey);
        return form;
    }

    public String getContent() { return content; }
    public String getIdempotencyKey() { return idempotencyKey; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String content;
        private String idempotencyKey;

        /** @param v the required message content */
        public Builder content(String v) { this.content = v; return this; }

        public Builder idempotencyKey(String v) { this.idempotencyKey = v; return this; }

        public CreateUserDefinedMessageRequest build() {
            return new CreateUserDefinedMessageRequest(this);
        }
    }
}
