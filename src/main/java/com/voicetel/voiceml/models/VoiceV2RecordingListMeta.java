package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Meta envelope of a Recording Configurations list page. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV2RecordingListMeta {
    @JsonProperty("direct_token") private Boolean directToken;
    @JsonProperty("list_key") private String listKey;
    @JsonProperty("next_token") private String nextToken;
    @JsonProperty("page_size") private Integer pageSize;
    @JsonProperty("previous_token") private String previousToken;

    /** @return the direct_token value, or null when unset */
    public Boolean getDirectToken() { return directToken; }

    /** @param v the direct_token value to set */
    public void setDirectToken(Boolean v) { this.directToken = v; }

    /** @return the list_key value, or null when unset */
    public String getListKey() { return listKey; }

    /** @param v the list_key value to set */
    public void setListKey(String v) { this.listKey = v; }

    /** @return the next_token value, or null when unset */
    public String getNextToken() { return nextToken; }

    /** @param v the next_token value to set */
    public void setNextToken(String v) { this.nextToken = v; }

    /** @return the page_size value, or null when unset */
    public Integer getPageSize() { return pageSize; }

    /** @param v the page_size value to set */
    public void setPageSize(Integer v) { this.pageSize = v; }

    /** @return the previous_token value, or null when unset */
    public String getPreviousToken() { return previousToken; }

    /** @param v the previous_token value to set */
    public void setPreviousToken(String v) { this.previousToken = v; }
}
