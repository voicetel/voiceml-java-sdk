package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A newly created API signing key, including its one-time secret. Store the secret immediately;
 * subsequent fetch and list responses do not contain it. {@link #toString()} redacts it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class NewKey extends Key {

    @JsonProperty("secret") private String secret;

    public String getSecret() { return secret; }
    public void setSecret(String v) { this.secret = v; }

    @Override
    public String toString() {
        return "NewKey{sid=" + getSid()
                + ", friendlyName=" + getFriendlyName()
                + ", dateCreated=" + getDateCreated()
                + ", dateUpdated=" + getDateUpdated()
                + ", secret=[redacted]}";
    }
}
