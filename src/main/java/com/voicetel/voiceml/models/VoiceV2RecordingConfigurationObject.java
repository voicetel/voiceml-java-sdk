package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Configuration object of a Voice v2 Recording Configuration. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingConfigurationObject {
    @JsonProperty("callRecordingStatusCallback") private VoiceV2RecordingStatusCallback callRecordingStatusCallback;
    @JsonProperty("compositionPolicy") private VoiceV2RecordingCompositionPolicy compositionPolicy;
    @JsonProperty("conferenceRecordingStatusCallback") private VoiceV2RecordingStatusCallback conferenceRecordingStatusCallback;
    @JsonProperty("configurationType") private String configurationType;
    @JsonProperty("features") private java.util.List<VoiceV2RecordingFeature> features;
    @JsonProperty("mediaTransformations") private java.util.List<VoiceV2RecordingMediaTransformation> mediaTransformations;

    /** @return the callRecordingStatusCallback value, or null when unset */
    public VoiceV2RecordingStatusCallback getCallRecordingStatusCallback() { return callRecordingStatusCallback; }

    /** @param v the callRecordingStatusCallback value to set */
    public void setCallRecordingStatusCallback(VoiceV2RecordingStatusCallback v) { this.callRecordingStatusCallback = v; }

    /** @return the compositionPolicy value, or null when unset */
    public VoiceV2RecordingCompositionPolicy getCompositionPolicy() { return compositionPolicy; }

    /** @param v the compositionPolicy value to set */
    public void setCompositionPolicy(VoiceV2RecordingCompositionPolicy v) { this.compositionPolicy = v; }

    /** @return the conferenceRecordingStatusCallback value, or null when unset */
    public VoiceV2RecordingStatusCallback getConferenceRecordingStatusCallback() { return conferenceRecordingStatusCallback; }

    /** @param v the conferenceRecordingStatusCallback value to set */
    public void setConferenceRecordingStatusCallback(VoiceV2RecordingStatusCallback v) { this.conferenceRecordingStatusCallback = v; }

    /** @return the configurationType value, or null when unset */
    public String getConfigurationType() { return configurationType; }

    /** @param v the configurationType value to set */
    public void setConfigurationType(String v) { this.configurationType = v; }

    /** @return the features value, or null when unset */
    public java.util.List<VoiceV2RecordingFeature> getFeatures() { return features; }

    /** @param v the features value to set */
    public void setFeatures(java.util.List<VoiceV2RecordingFeature> v) { this.features = v; }

    /** @return the mediaTransformations value, or null when unset */
    public java.util.List<VoiceV2RecordingMediaTransformation> getMediaTransformations() { return mediaTransformations; }

    /** @param v the mediaTransformations value to set */
    public void setMediaTransformations(java.util.List<VoiceV2RecordingMediaTransformation> v) { this.mediaTransformations = v; }
}
