package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Result of an atomic DialingPermissions bulk country update. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV1DialingPermissionsCountryBulkUpdate {

    @JsonProperty("update_count") private Integer updateCount;
    @JsonProperty("update_request") private String updateRequest;

    public Integer getUpdateCount() { return updateCount; }
    public String getUpdateRequest() { return updateRequest; }

    public void setUpdateCount(Integer v) { this.updateCount = v; }
    public void setUpdateRequest(String v) { this.updateRequest = v; }
}
