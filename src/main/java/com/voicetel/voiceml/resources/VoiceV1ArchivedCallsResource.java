package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;

import java.time.LocalDate;

/** Operations on {@code /v1/Archives/{Date}/Calls/{Sid}}. */
public final class VoiceV1ArchivedCallsResource extends BaseResource {

    public VoiceV1ArchivedCallsResource(Transport transport) {
        super(transport);
    }

    /**
     * {@code DELETE /v1/Archives/{Date}/Calls/{Sid}}: delete an archived call record from Bulk
     * Export. This does not delete the live Voice API call record. Unknown calls and repeated
     * deletion are idempotent {@code 204} responses.
     *
     * @param date the call date in UTC, {@code YYYY-MM-DD}
     * @param callSid the Twilio-provided Call SID
     */
    public void delete(String date, String callSid) {
        transport.request("DELETE", "/v1/Archives/" + seg(date) + "/Calls/" + seg(callSid), null, null);
    }

    /**
     * @param date the call date in UTC
     * @param callSid the Twilio-provided Call SID
     * @see #delete(String, String)
     */
    public void delete(LocalDate date, String callSid) {
        delete(date.toString(), callSid);
    }
}
