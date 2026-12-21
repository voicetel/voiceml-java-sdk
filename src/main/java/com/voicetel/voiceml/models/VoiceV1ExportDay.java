package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** One exported Calls Day file from Bulk Export. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV1ExportDay {

    @JsonProperty("create_date") private String createDate;
    @JsonProperty("day") private String day;
    @JsonProperty("friendly_name") private String friendlyName;
    @JsonProperty("redirect_to") private String redirectTo;
    @JsonProperty("resource_type") private String resourceType;
    @JsonProperty("size") private Long size;

    public String getCreateDate() { return createDate; }
    public String getDay() { return day; }
    public String getFriendlyName() { return friendlyName; }
    public String getRedirectTo() { return redirectTo; }
    public String getResourceType() { return resourceType; }
    public Long getSize() { return size; }

    public void setCreateDate(String v) { this.createDate = v; }
    public void setDay(String v) { this.day = v; }
    public void setFriendlyName(String v) { this.friendlyName = v; }
    public void setRedirectTo(String v) { this.redirectTo = v; }
    public void setResourceType(String v) { this.resourceType = v; }
    public void setSize(Long v) { this.size = v; }
}
