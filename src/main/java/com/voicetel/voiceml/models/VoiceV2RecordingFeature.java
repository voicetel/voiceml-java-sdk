package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** One features entry of a Recording Configuration. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingFeature {
    @JsonProperty("description") private String description;
    @JsonProperty("featureId") private String featureId;
    @JsonProperty("type") private String type;

    /** @return the description value, or null when unset */
    public String getDescription() { return description; }

    /** @param v the description value to set */
    public void setDescription(String v) { this.description = v; }

    /** @return the featureId value, or null when unset */
    public String getFeatureId() { return featureId; }

    /** @param v the featureId value to set */
    public void setFeatureId(String v) { this.featureId = v; }

    /** @return the type value, or null when unset */
    public String getType() { return type; }

    /** @param v the type value to set */
    public void setType(String v) { this.type = v; }
}
