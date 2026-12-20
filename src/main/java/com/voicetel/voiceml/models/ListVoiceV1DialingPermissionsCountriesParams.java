package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Query parameters for {@code GET /v1/DialingPermissions/Countries}. */
public final class ListVoiceV1DialingPermissionsCountriesParams {

    private final String isoCode;
    private final String continent;
    private final String countryCode;
    private final String lowRiskNumbersEnabled;
    private final String highRiskSpecialNumbersEnabled;
    private final String highRiskTollfraudNumbersEnabled;
    private final Integer pageSize;
    private final Integer page;
    private final String pageToken;

    private ListVoiceV1DialingPermissionsCountriesParams(Builder b) {
        this.isoCode = b.isoCode;
        this.continent = b.continent;
        this.countryCode = b.countryCode;
        this.lowRiskNumbersEnabled = b.lowRiskNumbersEnabled;
        this.highRiskSpecialNumbersEnabled = b.highRiskSpecialNumbersEnabled;
        this.highRiskTollfraudNumbersEnabled = b.highRiskTollfraudNumbersEnabled;
        this.pageSize = b.pageSize;
        this.page = b.page;
        this.pageToken = b.pageToken;
    }

    public Map<String, Object> toQuery() {
        Map<String, Object> query = new LinkedHashMap<>();
        if (isoCode != null) query.put("IsoCode", isoCode);
        if (continent != null) query.put("Continent", continent);
        if (countryCode != null) query.put("CountryCode", countryCode);
        if (lowRiskNumbersEnabled != null) query.put("LowRiskNumbersEnabled", lowRiskNumbersEnabled);
        if (highRiskSpecialNumbersEnabled != null) {
            query.put("HighRiskSpecialNumbersEnabled", highRiskSpecialNumbersEnabled);
        }
        if (highRiskTollfraudNumbersEnabled != null) {
            query.put("HighRiskTollfraudNumbersEnabled", highRiskTollfraudNumbersEnabled);
        }
        if (pageSize != null) query.put("PageSize", pageSize);
        if (page != null) query.put("Page", page);
        if (pageToken != null) query.put("PageToken", pageToken);
        return query;
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String isoCode;
        private String continent;
        private String countryCode;
        private String lowRiskNumbersEnabled;
        private String highRiskSpecialNumbersEnabled;
        private String highRiskTollfraudNumbersEnabled;
        private Integer pageSize;
        private Integer page;
        private String pageToken;

        public Builder isoCode(String v) { this.isoCode = v; return this; }
        public Builder continent(String v) { this.continent = v; return this; }
        public Builder countryCode(String v) { this.countryCode = v; return this; }
        public Builder lowRiskNumbersEnabled(String v) { this.lowRiskNumbersEnabled = v; return this; }
        public Builder highRiskSpecialNumbersEnabled(String v) {
            this.highRiskSpecialNumbersEnabled = v;
            return this;
        }
        public Builder highRiskTollfraudNumbersEnabled(String v) {
            this.highRiskTollfraudNumbersEnabled = v;
            return this;
        }
        public Builder pageSize(Integer v) { this.pageSize = v; return this; }
        public Builder page(Integer v) { this.page = v; return this; }
        public Builder pageToken(String v) { this.pageToken = v; return this; }

        public ListVoiceV1DialingPermissionsCountriesParams build() {
            return new ListVoiceV1DialingPermissionsCountriesParams(this);
        }
    }
}
