package com.voicetel.voiceml;

import com.voicetel.voiceml.models.Recording;
import com.voicetel.voiceml.models.StartRecordingRequest;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Wire-level coverage for the canonical 0.9.9 recording-create {@code Trim} request field. */
class V099Test {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String A = "/2010-04-01/Accounts/" + ACCOUNT;

    @Test
    void recordingCreateSendsTrim() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"RE1\",\"account_sid\":\"" + ACCOUNT + "\"}");
            VoicemlClient client = mock.client(0);
            Recording rec = client.calls().startRecording("CA1", StartRecordingRequest.builder()
                    .recordingTrack("inbound")
                    .trim("trim-silence")
                    .build());

            MockHttp.Req r = mock.only();
            assertThat(r.method + " " + r.rawPath).isEqualTo("POST " + A + "/Calls/CA1/Recordings.json");
            WireAssert.exactPairs(r.body, "RecordingTrack=inbound", "Trim=trim-silence");
            assertThat(rec.getSid()).isEqualTo("RE1");
        }
    }

    @Test
    void recordingCreateTrimOmittedWhenUnset() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"RE1\"}");
            VoicemlClient client = mock.client(0);
            StartRecordingRequest withTrim = StartRecordingRequest.builder().trim("do-not-trim").build();
            StartRecordingRequest withoutTrim = StartRecordingRequest.builder().playBeep(false).build();

            client.calls().startRecording("CA1", withTrim);
            client.calls().startRecording("CA1", withoutTrim);

            assertThat(withTrim.getTrim()).isEqualTo("do-not-trim");
            assertThat(withoutTrim.getTrim()).isNull();
            Map<String, Object> withTrimForm = withTrim.toForm();
            assertThat(withTrimForm).containsEntry("Trim", "do-not-trim");
            assertThat(withoutTrim.toForm()).doesNotContainKey("Trim");
            WireAssert.exactPairs(mock.requests.get(0).body, "Trim=do-not-trim");
            WireAssert.exactPairs(mock.requests.get(1).body, "PlayBeep=false");
        }
    }
}
