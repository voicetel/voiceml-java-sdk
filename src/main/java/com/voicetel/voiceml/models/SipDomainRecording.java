package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Recording settings for a SIP domain. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SipDomainRecording {

    @JsonProperty("mode") private String mode;
    @JsonProperty("trim") private String trim;

    public String getMode() { return mode; }
    public String getTrim() { return trim; }

    public void setMode(String v) { this.mode = v; }
    public void setTrim(String v) { this.trim = v; }
}
