package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** One high-risk special prefix for a DialingPermissions country. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV1DialingPermissionsHrsPrefix {

    @JsonProperty("prefix") private String prefix;

    public String getPrefix() { return prefix; }
    public void setPrefix(String v) { this.prefix = v; }
}
