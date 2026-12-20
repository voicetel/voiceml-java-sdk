package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Response from {@code POST /Calls/{CallSid}/UserDefinedMessages}. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDefinedMessage {

    @JsonProperty("account_sid") private String accountSid;
    @JsonProperty("call_sid") private String callSid;
    @JsonProperty("date_created") private String dateCreated;
    @JsonProperty("sid") private String sid;

    public String getAccountSid() { return accountSid; }
    public String getCallSid() { return callSid; }
    public String getDateCreated() { return dateCreated; }
    public String getSid() { return sid; }

    public void setAccountSid(String v) { this.accountSid = v; }
    public void setCallSid(String v) { this.callSid = v; }
    public void setDateCreated(String v) { this.dateCreated = v; }
    public void setSid(String v) { this.sid = v; }
}
