package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** A country in the Voice v1 DialingPermissions API. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VoiceV1DialingPermissionsCountry {

    @JsonProperty("continent") private String continent;
    @JsonProperty("country_codes") private List<String> countryCodes = new ArrayList<>();
    @JsonProperty("high_risk_special_numbers_enabled") private Boolean highRiskSpecialNumbersEnabled;
    @JsonProperty("high_risk_tollfraud_numbers_enabled") private Boolean highRiskTollfraudNumbersEnabled;
    @JsonProperty("iso_code") private String isoCode;
    @JsonProperty("links") private Map<String, String> links;
    @JsonProperty("low_risk_numbers_enabled") private Boolean lowRiskNumbersEnabled;
    @JsonProperty("name") private String name;
    @JsonProperty("url") private String url;

    public String getContinent() { return continent; }
    /** @return {@code country_codes}; {@code null} when the server sends {@code null} */
    public List<String> getCountryCodes() { return countryCodes; }
    public Boolean getHighRiskSpecialNumbersEnabled() { return highRiskSpecialNumbersEnabled; }
    public Boolean getHighRiskTollfraudNumbersEnabled() { return highRiskTollfraudNumbersEnabled; }
    public String getIsoCode() { return isoCode; }
    public Map<String, String> getLinks() { return links; }
    public Boolean getLowRiskNumbersEnabled() { return lowRiskNumbersEnabled; }
    public String getName() { return name; }
    public String getUrl() { return url; }

    public void setContinent(String v) { this.continent = v; }
    public void setCountryCodes(List<String> v) { this.countryCodes = v; }
    public void setHighRiskSpecialNumbersEnabled(Boolean v) { this.highRiskSpecialNumbersEnabled = v; }
    public void setHighRiskTollfraudNumbersEnabled(Boolean v) { this.highRiskTollfraudNumbersEnabled = v; }
    public void setIsoCode(String v) { this.isoCode = v; }
    public void setLinks(Map<String, String> v) { this.links = v; }
    public void setLowRiskNumbersEnabled(Boolean v) { this.lowRiskNumbersEnabled = v; }
    public void setName(String v) { this.name = v; }
    public void setUrl(String v) { this.url = v; }
}
