package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/** Paginated high-risk special prefix response. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV1DialingPermissionsHrsPrefixList implements MetaPage {

    @JsonProperty("content")
    private List<VoiceV1DialingPermissionsHrsPrefix> content = new ArrayList<>();

    @JsonProperty("meta")
    private VoiceV1Meta meta;

    public List<VoiceV1DialingPermissionsHrsPrefix> getContent() { return content; }
    public VoiceV1Meta getMeta() { return meta; }

    public void setContent(List<VoiceV1DialingPermissionsHrsPrefix> v) {
        this.content = v != null ? v : new ArrayList<>();
    }
    public void setMeta(VoiceV1Meta v) { this.meta = v; }
}
