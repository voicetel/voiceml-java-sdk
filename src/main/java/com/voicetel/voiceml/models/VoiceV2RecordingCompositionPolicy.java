package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Composition policy (channels, track, trim) of a Recording Configuration. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingCompositionPolicy {
    @JsonProperty("channels") private String channels;
    @JsonProperty("track") private String track;
    @JsonProperty("trim") private String trim;

    /** @return the channels value, or null when unset */
    public String getChannels() { return channels; }

    /** @param v the channels value to set */
    public void setChannels(String v) { this.channels = v; }

    /** @return the track value, or null when unset */
    public String getTrack() { return track; }

    /** @param v the track value to set */
    public void setTrack(String v) { this.track = v; }

    /** @return the trim value, or null when unset */
    public String getTrim() { return trim; }

    /** @param v the trim value to set */
    public void setTrim(String v) { this.trim = v; }
}
