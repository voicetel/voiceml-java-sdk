package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/** Paginated Auth-namespaced SIP domain mapping response, whose item array is {@code contents}. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SipAuthDomainMappingList extends Page {

    @JsonProperty("contents")
    private List<SipAuthDomainMapping> contents = new ArrayList<>();

    public List<SipAuthDomainMapping> getContents() { return contents; }
    public void setContents(List<SipAuthDomainMapping> v) {
        this.contents = v != null ? v : new ArrayList<>();
    }
}
