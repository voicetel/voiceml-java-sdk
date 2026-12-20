package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/** Paginated DialingPermissions country response. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV1DialingPermissionsCountryList implements MetaPage {

    @JsonProperty("content")
    private List<VoiceV1DialingPermissionsCountry> content = new ArrayList<>();

    @JsonProperty("meta")
    private VoiceV1Meta meta;

    public List<VoiceV1DialingPermissionsCountry> getContent() { return content; }
    public VoiceV1Meta getMeta() { return meta; }

    public void setContent(List<VoiceV1DialingPermissionsCountry> v) {
        this.content = v != null ? v : new ArrayList<>();
    }
    public void setMeta(VoiceV1Meta v) { this.meta = v; }
}
