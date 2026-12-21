package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/** Paginated {@code /v1/Exports/Calls/Days} response — {@code days} + {@code meta}. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV1ExportDayList implements MetaPage {

    @JsonProperty("days")
    private List<VoiceV1ExportDay> days = new ArrayList<>();

    @JsonProperty("meta")
    private VoiceV1Meta meta;

    public List<VoiceV1ExportDay> getDays() { return days; }
    public VoiceV1Meta getMeta() { return meta; }

    public void setDays(List<VoiceV1ExportDay> v) {
        this.days = v != null ? v : new ArrayList<>();
    }
    public void setMeta(VoiceV1Meta v) { this.meta = v; }
}
