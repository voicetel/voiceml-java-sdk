package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Single-use device provisioning activation code for one SIP credential. This VoiceML extension
 * returns the code once; {@code expiresAt} is an RFC 3339 timestamp.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SipProvisionCode {

    @JsonProperty("sid")
    private String sid;

    @JsonProperty("code")
    private String code;

    @JsonProperty("expires_at")
    private String expiresAt;

    public String getSid() { return sid; }
    public String getCode() { return code; }
    public String getExpiresAt() { return expiresAt; }

    public void setSid(String v) { this.sid = v; }
    public void setCode(String v) { this.code = v; }
    public void setExpiresAt(String v) { this.expiresAt = v; }
}
