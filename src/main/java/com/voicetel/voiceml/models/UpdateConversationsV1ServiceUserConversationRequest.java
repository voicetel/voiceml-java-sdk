package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Form body for updating a service-scoped User Conversation. */
public final class UpdateConversationsV1ServiceUserConversationRequest {

    private final Integer lastReadMessageIndex;
    private final String lastReadTimestamp;
    private final String notificationLevel;

    private UpdateConversationsV1ServiceUserConversationRequest(Builder b) {
        this.lastReadMessageIndex = b.lastReadMessageIndex;
        this.lastReadTimestamp = b.lastReadTimestamp;
        this.notificationLevel = b.notificationLevel;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> f = new LinkedHashMap<>();
        if (lastReadMessageIndex != null) f.put("LastReadMessageIndex", lastReadMessageIndex);
        if (lastReadTimestamp != null) f.put("LastReadTimestamp", lastReadTimestamp);
        if (notificationLevel != null) f.put("NotificationLevel", notificationLevel);
        return f;
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private Integer lastReadMessageIndex;
        private String lastReadTimestamp;
        private String notificationLevel;

        public Builder lastReadMessageIndex(Integer v) { this.lastReadMessageIndex = v; return this; }
        public Builder lastReadTimestamp(String s) { this.lastReadTimestamp = s; return this; }
        public Builder notificationLevel(String s) { this.notificationLevel = s; return this; }

        public UpdateConversationsV1ServiceUserConversationRequest build() {
            return new UpdateConversationsV1ServiceUserConversationRequest(this);
        }
    }
}
