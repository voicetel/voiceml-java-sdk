package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Form body for {@code POST /Calls/{CallSid}/UserDefinedMessageSubscriptions}. */
public final class CreateUserDefinedMessageSubscriptionRequest {

    private final String callback;
    private final String method;
    private final String idempotencyKey;

    private CreateUserDefinedMessageSubscriptionRequest(Builder b) {
        this.callback = b.callback;
        this.method = b.method;
        this.idempotencyKey = b.idempotencyKey;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (callback != null) form.put("Callback", callback);
        if (method != null) form.put("Method", method);
        if (idempotencyKey != null) form.put("IdempotencyKey", idempotencyKey);
        return form;
    }

    public String getCallback() { return callback; }
    public String getMethod() { return method; }
    public String getIdempotencyKey() { return idempotencyKey; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String callback;
        private String method;
        private String idempotencyKey;

        /** @param v the required subscription callback URL */
        public Builder callback(String v) { this.callback = v; return this; }

        /** @param v callback HTTP method, {@code GET} or {@code POST} */
        public Builder method(String v) { this.method = v; return this; }

        public Builder idempotencyKey(String v) { this.idempotencyKey = v; return this; }

        public CreateUserDefinedMessageSubscriptionRequest build() {
            return new CreateUserDefinedMessageSubscriptionRequest(this);
        }
    }
}
