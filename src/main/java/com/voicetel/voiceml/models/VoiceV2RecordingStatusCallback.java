package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Callback block inside a Recording Configuration. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingStatusCallback {
    @JsonProperty("events") private java.util.List<String> events;
    @JsonProperty("method") private String method;
    @JsonProperty("url") private String url;

    /** @return the events value, or null when unset */
    public java.util.List<String> getEvents() { return events; }

    /** @param v the events value to set */
    public void setEvents(java.util.List<String> v) { this.events = v; }

    /** @return the method value, or null when unset */
    public String getMethod() { return method; }

    /** @param v the method value to set */
    public void setMethod(String v) { this.method = v; }

    /** @return the url value, or null when unset */
    public String getUrl() { return url; }

    /** @param v the url value to set */
    public void setUrl(String v) { this.url = v; }
}
