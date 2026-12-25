package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** One {content, meta} page of Recording Configurations. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingConfigurationList {
    @JsonProperty("content") private java.util.List<VoiceV2RecordingConfiguration> content;
    @JsonProperty("meta") private VoiceV2RecordingListMeta meta;

    /** @return the content value, or null when unset */
    public java.util.List<VoiceV2RecordingConfiguration> getContent() { return content; }

    /** @param v the content value to set */
    public void setContent(java.util.List<VoiceV2RecordingConfiguration> v) { this.content = v; }

    /** @return the meta value, or null when unset */
    public VoiceV2RecordingListMeta getMeta() { return meta; }

    /** @param v the meta value to set */
    public void setMeta(VoiceV2RecordingListMeta v) { this.meta = v; }
}
