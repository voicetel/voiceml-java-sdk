package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.VoiceV1ExportDayList;

import java.time.LocalDate;

/** Operations on {@code /v1/Exports/Calls/Days[/{Day}]}. */
public final class VoiceV1ExportDaysResource extends BaseResource {

    public VoiceV1ExportDaysResource(Transport transport) {
        super(transport);
    }

    /** {@code GET /v1/Exports/Calls/Days}: list exported Calls Day files. */
    public VoiceV1ExportDayList list() {
        return decode(transport.request("GET", "/v1/Exports/Calls/Days", null, null),
                VoiceV1ExportDayList.class);
    }

    /**
     * {@code GET /v1/Exports/Calls/Days/{Day}}: fetch a gzip JSON-lines Calls Day file.
     * The presigned redirect is followed without forwarding the API credentials to another origin.
     *
     * @param day the UTC day of the exported Calls file, {@code YYYY-MM-DD}
     * @return the downloaded file bytes
     */
    public Transport.BinaryResponse fetch(String day) {
        return transport.fetchBinary("/v1/Exports/Calls/Days/" + seg(day), "*/*");
    }

    /**
     * @param day the UTC day of the exported Calls file
     * @return the downloaded file bytes
     * @see #fetch(String)
     */
    public Transport.BinaryResponse fetch(LocalDate day) {
        return fetch(day.toString());
    }
}
