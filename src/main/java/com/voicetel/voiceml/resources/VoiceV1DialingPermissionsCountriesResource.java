package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.ListVoiceV1DialingPermissionsCountriesParams;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsCountry;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsCountryList;

import java.util.Map;

/** Operations on {@code /v1/DialingPermissions/Countries}. */
public final class VoiceV1DialingPermissionsCountriesResource extends BaseResource {

    public VoiceV1DialingPermissionsCountriesResource(Transport transport) {
        super(transport);
    }

    public VoiceV1DialingPermissionsCountryList list(ListVoiceV1DialingPermissionsCountriesParams params) {
        Map<String, Object> query = params != null ? params.toQuery() : null;
        return decode(
                transport.request("GET", "/v1/DialingPermissions/Countries", query, null),
                VoiceV1DialingPermissionsCountryList.class);
    }

    public VoiceV1DialingPermissionsCountryList list() {
        return list(null);
    }

    public VoiceV1DialingPermissionsCountry fetch(String isoCode) {
        return decode(
                transport.request("GET", "/v1/DialingPermissions/Countries/" + seg(isoCode), null, null),
                VoiceV1DialingPermissionsCountry.class);
    }

    /** @return the high-risk special prefixes scoped to {@code isoCode} */
    public VoiceV1DialingPermissionsHighRiskSpecialPrefixesResource highRiskSpecialPrefixes(String isoCode) {
        return new VoiceV1DialingPermissionsHighRiskSpecialPrefixesResource(transport, isoCode);
    }
}
