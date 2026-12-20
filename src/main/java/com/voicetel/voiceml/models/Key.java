package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** An API signing key. The secret is returned only by {@link NewKey}. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Key {

    @JsonProperty("sid") private String sid;
    @JsonProperty("friendly_name") private String friendlyName;
    @JsonProperty("date_created") private String dateCreated;
    @JsonProperty("date_updated") private String dateUpdated;

    public String getSid() { return sid; }
    public String getFriendlyName() { return friendlyName; }
    public String getDateCreated() { return dateCreated; }
    public String getDateUpdated() { return dateUpdated; }

    public void setSid(String v) { this.sid = v; }
    public void setFriendlyName(String v) { this.friendlyName = v; }
    public void setDateCreated(String v) { this.dateCreated = v; }
    public void setDateUpdated(String v) { this.dateUpdated = v; }
}
