package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** A Voice v2 Recording Configuration resource. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingConfiguration {
    @JsonProperty("account_sid") private String accountSid;
    @JsonProperty("configuration") private VoiceV2RecordingConfigurationObject configuration;
    @JsonProperty("date_created") private String dateCreated;
    @JsonProperty("date_updated") private String dateUpdated;
    @JsonProperty("description") private String description;
    @JsonProperty("id") private String id;
    @JsonProperty("unique_name") private String uniqueName;

    /** @return the account_sid value, or null when unset */
    public String getAccountSid() { return accountSid; }

    /** @param v the account_sid value to set */
    public void setAccountSid(String v) { this.accountSid = v; }

    /** @return the configuration value, or null when unset */
    public VoiceV2RecordingConfigurationObject getConfiguration() { return configuration; }

    /** @param v the configuration value to set */
    public void setConfiguration(VoiceV2RecordingConfigurationObject v) { this.configuration = v; }

    /** @return the date_created value, or null when unset */
    public String getDateCreated() { return dateCreated; }

    /** @param v the date_created value to set */
    public void setDateCreated(String v) { this.dateCreated = v; }

    /** @return the date_updated value, or null when unset */
    public String getDateUpdated() { return dateUpdated; }

    /** @param v the date_updated value to set */
    public void setDateUpdated(String v) { this.dateUpdated = v; }

    /** @return the description value, or null when unset */
    public String getDescription() { return description; }

    /** @param v the description value to set */
    public void setDescription(String v) { this.description = v; }

    /** @return the id value, or null when unset */
    public String getId() { return id; }

    /** @param v the id value to set */
    public void setId(String v) { this.id = v; }

    /** @return the unique_name value, or null when unset */
    public String getUniqueName() { return uniqueName; }

    /** @param v the unique_name value to set */
    public void setUniqueName(String v) { this.uniqueName = v; }
}
