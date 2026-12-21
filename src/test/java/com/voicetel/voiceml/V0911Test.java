package com.voicetel.voiceml;

import com.voicetel.voiceml.exceptions.ValidationException;
import com.voicetel.voiceml.models.CreateMessageFeedbackRequest;
import com.voicetel.voiceml.models.CreateParticipantRequest;
import com.voicetel.voiceml.models.UpdateCallRequest;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Wire-level coverage for the canonical 0.9.11 request fields. */
class V0911Test {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String A = "/2010-04-01/Accounts/" + ACCOUNT;

    @Test
    void updateCallSendsTimeLimit() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"sid\":\"CA1\",\"account_sid\":\"" + ACCOUNT + "\",\"status\":\"in-progress\"}");
            VoicemlClient client = mock.client(0);
            client.calls().update("CA1", UpdateCallRequest.builder().timeLimit(90).build());

            MockHttp.Req r = mock.only();
            assertThat(r.method + " " + r.rawPath).isEqualTo("POST " + A + "/Calls/CA1.json");
            WireAssert.exactPairs(r.body, "TimeLimit=90");
        }
    }

    @Test
    void participantCreateSendsByoc() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"call_sid\":\"CA1\",\"conference_sid\":\"CF1\"}");
            VoicemlClient client = mock.client(0);
            client.conferences().createParticipant("CF1", CreateParticipantRequest.builder()
                    .from("+15005550006")
                    .to("+15005550007")
                    .byoc("BY0123456789abcdef0123456789abcdef")
                    .build());

            MockHttp.Req r = mock.only();
            assertThat(r.method + " " + r.rawPath).isEqualTo("POST " + A + "/Conferences/CF1/Participants.json");
            WireAssert.exactPairs(r.body,
                    "From=%2B15005550006",
                    "To=%2B15005550007",
                    "Byoc=BY0123456789abcdef0123456789abcdef");
        }
    }

    @Test
    void messageFeedbackRequiresOutcome() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"account_sid\":\"" + ACCOUNT + "\",\"message_sid\":\"SM1\","
                    + "\"outcome\":\"unconfirmed\",\"date_created\":\"Sat, 17 Oct 2026 10:00:00 +0000\","
                    + "\"date_updated\":\"Sat, 17 Oct 2026 10:00:00 +0000\","
                    + "\"uri\":\"/2010-04-01/Accounts/" + ACCOUNT + "/Messages/SM1/Feedback.json\"}");
            VoicemlClient client = mock.client(0);
            client.messages().createFeedback("SM1", CreateMessageFeedbackRequest.builder()
                    .outcome("unconfirmed").build());

            MockHttp.Req r = mock.only();
            assertThat(r.rawPath).isEqualTo(A + "/Messages/SM1/Feedback.json");
            WireAssert.exactPairs(r.body, "Outcome=unconfirmed");
            assertThatThrownBy(() -> client.messages().createFeedback("SM1", null))
                    .isInstanceOf(ValidationException.class);
            assertThatThrownBy(() -> client.messages().createFeedback("SM1",
                    CreateMessageFeedbackRequest.builder().build()))
                    .isInstanceOf(ValidationException.class);
        }
    }
}
