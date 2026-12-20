package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** A call-scoped user-defined-message subscription. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDefinedMessageSubscription {

    @JsonProperty("sid") private String sid;
    @JsonProperty("account_sid") private String accountSid;
    @JsonProperty("call_sid") private String callSid;
    @JsonProperty("date_created") private String dateCreated;
    @JsonProperty("uri") private String uri;

    public String getSid() { return sid; }
    public String getAccountSid() { return accountSid; }
    public String getCallSid() { return callSid; }
    public String getDateCreated() { return dateCreated; }
    public String getUri() { return uri; }

    public void setSid(String v) { this.sid = v; }
    public void setAccountSid(String v) { this.accountSid = v; }
    public void setCallSid(String v) { this.callSid = v; }
    public void setDateCreated(String v) { this.dateCreated = v; }
    public void setUri(String v) { this.uri = v; }
}
