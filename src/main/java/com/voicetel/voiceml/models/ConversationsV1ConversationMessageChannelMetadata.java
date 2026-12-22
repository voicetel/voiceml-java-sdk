package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/** Channel-specific metadata associated with a Conversation Message. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConversationsV1ConversationMessageChannelMetadata {

    @JsonProperty("conversation_sid") private String conversationSid;
    @JsonProperty("message_sid") private String messageSid;
    @JsonProperty("type") private String type;
    @JsonProperty("data") private Map<String, Object> data;
    @JsonProperty("url") private String url;

    public String getConversationSid() { return conversationSid; }
    public String getMessageSid() { return messageSid; }
    public String getType() { return type; }
    public Map<String, Object> getData() { return data; }
    public String getUrl() { return url; }

    public void setConversationSid(String v) { this.conversationSid = v; }
    public void setMessageSid(String v) { this.messageSid = v; }
    public void setType(String v) { this.type = v; }
    public void setData(Map<String, Object> v) { this.data = v; }
    public void setUrl(String v) { this.url = v; }
}
