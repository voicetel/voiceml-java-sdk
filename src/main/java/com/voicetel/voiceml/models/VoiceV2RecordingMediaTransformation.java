package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** One mediaTransformations entry of a Recording Configuration. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingMediaTransformation {
    @JsonProperty("description") private String description;
    @JsonProperty("mediaTransformationId") private String mediaTransformationId;
    @JsonProperty("type") private String type;

    /** @return the description value, or null when unset */
    public String getDescription() { return description; }

    /** @param v the description value to set */
    public void setDescription(String v) { this.description = v; }

    /** @return the mediaTransformationId value, or null when unset */
    public String getMediaTransformationId() { return mediaTransformationId; }

    /** @param v the mediaTransformationId value to set */
    public void setMediaTransformationId(String v) { this.mediaTransformationId = v; }

    /** @return the type value, or null when unset */
    public String getType() { return type; }

    /** @param v the type value to set */
    public void setType(String v) { this.type = v; }
}
