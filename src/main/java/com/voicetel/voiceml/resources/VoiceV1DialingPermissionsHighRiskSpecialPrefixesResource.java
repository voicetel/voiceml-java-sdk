package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.ListPageParams;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsHrsPrefixList;

import java.util.Map;

/** High-risk special prefixes scoped to one DialingPermissions country. */
public final class VoiceV1DialingPermissionsHighRiskSpecialPrefixesResource extends BaseResource {

    private final String isoCode;

    public VoiceV1DialingPermissionsHighRiskSpecialPrefixesResource(Transport transport, String isoCode) {
        super(transport);
        this.isoCode = isoCode;
    }

    private String base() {
        return "/v1/DialingPermissions/Countries/" + seg(isoCode) + "/HighRiskSpecialPrefixes";
    }

    public VoiceV1DialingPermissionsHrsPrefixList list(ListPageParams params) {
        Map<String, Object> query = params != null ? params.toQuery() : null;
        return decode(transport.request("GET", base(), query, null),
                VoiceV1DialingPermissionsHrsPrefixList.class);
    }

    public VoiceV1DialingPermissionsHrsPrefixList list() {
        return list(null);
    }
}
