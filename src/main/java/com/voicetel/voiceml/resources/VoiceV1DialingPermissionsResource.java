package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;

/** Voice v1 DialingPermissions country and bulk-update operations. */
public final class VoiceV1DialingPermissionsResource extends BaseResource {

    private final VoiceV1DialingPermissionsCountriesResource countries;
    private final VoiceV1DialingPermissionsBulkCountryUpdatesResource bulkCountryUpdates;

    public VoiceV1DialingPermissionsResource(Transport transport) {
        super(transport);
        this.countries = new VoiceV1DialingPermissionsCountriesResource(transport);
        this.bulkCountryUpdates = new VoiceV1DialingPermissionsBulkCountryUpdatesResource(transport);
    }

    public VoiceV1DialingPermissionsCountriesResource countries() {
        return countries;
    }

    public VoiceV1DialingPermissionsBulkCountryUpdatesResource bulkCountryUpdates() {
        return bulkCountryUpdates;
    }
}
