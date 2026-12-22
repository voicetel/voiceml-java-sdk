package com.voicetel.voiceml.models;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Form body for creating a service-scoped Conversation webhook. {@code Target} required. */
public final class CreateConversationsV1ServiceConversationScopedWebhookRequest {

    private final String target;
    private final String configurationUrl;
    private final String configurationMethod;
    private final String configurationFlowSid;
    private final List<String> configurationFilters;
    private final List<String> configurationTriggers;
    private final Integer configurationReplayAfter;

    private CreateConversationsV1ServiceConversationScopedWebhookRequest(Builder b) {
        this.target = b.target;
        this.configurationUrl = b.configurationUrl;
        this.configurationMethod = b.configurationMethod;
        this.configurationFlowSid = b.configurationFlowSid;
        this.configurationFilters = b.configurationFilters;
        this.configurationTriggers = b.configurationTriggers;
        this.configurationReplayAfter = b.configurationReplayAfter;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> f = new LinkedHashMap<>();
        if (target != null) f.put("Target", target);
        if (configurationUrl != null) f.put("Configuration.Url", configurationUrl);
        if (configurationMethod != null) f.put("Configuration.Method", configurationMethod);
        if (configurationFlowSid != null) f.put("Configuration.FlowSid", configurationFlowSid);
        if (configurationFilters != null && !configurationFilters.isEmpty()) {
            f.put("Configuration.Filters", configurationFilters);
        }
        if (configurationTriggers != null && !configurationTriggers.isEmpty()) {
            f.put("Configuration.Triggers", configurationTriggers);
        }
        if (configurationReplayAfter != null) f.put("Configuration.ReplayAfter", configurationReplayAfter);
        return f;
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String target;
        private String configurationUrl;
        private String configurationMethod;
        private String configurationFlowSid;
        private List<String> configurationFilters = new ArrayList<>();
        private List<String> configurationTriggers = new ArrayList<>();
        private Integer configurationReplayAfter;

        public Builder target(String s) { this.target = s; return this; }
        public Builder configurationUrl(String s) { this.configurationUrl = s; return this; }
        public Builder configurationMethod(String s) { this.configurationMethod = s; return this; }
        public Builder configurationFlowSid(String s) { this.configurationFlowSid = s; return this; }
        public Builder configurationFilters(List<String> v) {
            this.configurationFilters = v != null ? new ArrayList<>(v) : new ArrayList<>();
            return this;
        }
        public Builder addConfigurationFilter(String s) {
            this.configurationFilters.add(s);
            return this;
        }
        public Builder configurationTriggers(List<String> v) {
            this.configurationTriggers = v != null ? new ArrayList<>(v) : new ArrayList<>();
            return this;
        }
        public Builder addConfigurationTrigger(String s) {
            this.configurationTriggers.add(s);
            return this;
        }
        public Builder configurationReplayAfter(Integer v) { this.configurationReplayAfter = v; return this; }

        public CreateConversationsV1ServiceConversationScopedWebhookRequest build() {
            return new CreateConversationsV1ServiceConversationScopedWebhookRequest(this);
        }
    }
}
