package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/** Paginated {@code GET /Keys} response. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyList extends Page {

    @JsonProperty("keys")
    private List<Key> keys = new ArrayList<>();

    public List<Key> getKeys() { return keys; }
    public void setKeys(List<Key> v) { this.keys = v != null ? v : new ArrayList<>(); }
}
