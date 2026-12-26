package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A SIP domain user's voicemail message-waiting counts (VoiceML extension): what the user's
 * subscribed phones show as the message-waiting lamp (RFC 3842).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SipMessageWaiting {

    @JsonProperty("account_sid") private String accountSid;
    @JsonProperty("domain_sid") private String domainSid;
    @JsonProperty("username") private String username;
    @JsonProperty("new_messages") private Integer newMessages;
    @JsonProperty("old_messages") private Integer oldMessages;
    @JsonProperty("messages_waiting") private Boolean messagesWaiting;
    @JsonProperty("date_updated") private String dateUpdated;
    @JsonProperty("uri") private String uri;

    public String getAccountSid() { return accountSid; }
    public String getDomainSid() { return domainSid; }
    public String getUsername() { return username; }
    public Integer getNewMessages() { return newMessages; }
    public Integer getOldMessages() { return oldMessages; }
    public Boolean getMessagesWaiting() { return messagesWaiting; }
    public String getDateUpdated() { return dateUpdated; }
    public String getUri() { return uri; }

    public void setAccountSid(String v) { this.accountSid = v; }
    public void setDomainSid(String v) { this.domainSid = v; }
    public void setUsername(String v) { this.username = v; }
    public void setNewMessages(Integer v) { this.newMessages = v; }
    public void setOldMessages(Integer v) { this.oldMessages = v; }
    public void setMessagesWaiting(Boolean v) { this.messagesWaiting = v; }
    public void setDateUpdated(String v) { this.dateUpdated = v; }
    public void setUri(String v) { this.uri = v; }
}
