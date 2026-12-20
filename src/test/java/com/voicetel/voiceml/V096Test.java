package com.voicetel.voiceml;

import com.voicetel.voiceml.models.Call;
import com.voicetel.voiceml.models.CreateCallRequest;
import com.voicetel.voiceml.models.CreateKeyRequest;
import com.voicetel.voiceml.models.CreateParticipantRequest;
import com.voicetel.voiceml.models.CreateSipDomainRequest;
import com.voicetel.voiceml.models.CreateUserDefinedMessageRequest;
import com.voicetel.voiceml.models.CreateUserDefinedMessageSubscriptionRequest;
import com.voicetel.voiceml.models.CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest;
import com.voicetel.voiceml.models.Key;
import com.voicetel.voiceml.models.ListPageParams;
import com.voicetel.voiceml.models.ListVoiceV1DialingPermissionsCountriesParams;
import com.voicetel.voiceml.models.NewKey;
import com.voicetel.voiceml.models.Participant;
import com.voicetel.voiceml.models.SipAuthDomainMapping;
import com.voicetel.voiceml.models.SipAuthDomainMappingList;
import com.voicetel.voiceml.models.SipDomain;
import com.voicetel.voiceml.models.SipDomainRecording;
import com.voicetel.voiceml.models.UpdateKeyRequest;
import com.voicetel.voiceml.models.UpdateParticipantRequest;
import com.voicetel.voiceml.models.UpdateSipDomainRecordingRequest;
import com.voicetel.voiceml.models.UpdateSipDomainRequest;
import com.voicetel.voiceml.models.UserDefinedMessage;
import com.voicetel.voiceml.models.UserDefinedMessageSubscription;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsCountry;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsCountryBulkUpdate;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsCountryList;
import com.voicetel.voiceml.models.VoiceV1DialingPermissionsHrsPrefixList;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

/** Wire-level coverage for the canonical 0.9.7 operations and model shapes. */
class V096Test {

    private static final String ACCOUNT = "ACXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX";
    private static final String A = "/2010-04-01/Accounts/" + ACCOUNT;

    @Test
    void keysCrudAndSecretRedaction() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"SK1\",\"friendly_name\":\"signing\","
                            + "\"date_created\":\"created\",\"date_updated\":\"updated\",\"secret\":\"top-secret\"}")
                    .respond(200, "{\"keys\":[],\"page\":0,\"page_size\":50,\"uri\":\"/keys\"}")
                    .respond(200, "{\"sid\":\"SK1\",\"friendly_name\":\"signing\","
                            + "\"date_created\":\"created\",\"date_updated\":\"updated\"}")
                    .respond(200, "{\"sid\":\"SK1\",\"friendly_name\":\"renamed\","
                            + "\"date_created\":\"created\",\"date_updated\":\"updated\"}")
                    .respond(204, "");
            VoicemlClient client = mock.client(0);

            NewKey created = client.keys().create(CreateKeyRequest.builder().friendlyName("signing").build());
            client.keys().list(ListPageParams.builder().page(2).pageSize(25).pageToken("next token").build());
            Key fetched = client.keys().fetch("SK1");
            Key updated = client.keys().update("SK1", UpdateKeyRequest.builder().friendlyName("renamed").build());
            client.keys().delete("SK1");

            assertThat(created.getSecret()).isEqualTo("top-secret");
            assertThat(created.toString()).contains("[redacted]").doesNotContain("top-secret");
            assertThat(fetched.getSid()).isEqualTo("SK1");
            assertThat(updated.getFriendlyName()).isEqualTo("renamed");
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "POST " + A + "/Keys.json",
                    "GET " + A + "/Keys.json",
                    "GET " + A + "/Keys/SK1.json",
                    "POST " + A + "/Keys/SK1.json",
                    "DELETE " + A + "/Keys/SK1.json");
            assertThat(mock.requests.get(0).body).isEqualTo("FriendlyName=signing");
            assertThat(mock.requests.get(1).rawQuery).isEqualTo("Page=2&PageSize=25&PageToken=next+token");
            assertThat(mock.requests.get(3).body).isEqualTo("FriendlyName=renamed");
        }
    }

    @Test
    void userDefinedMessagesAndSubscriptions() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"KX1\",\"account_sid\":\"" + ACCOUNT
                            + "\",\"call_sid\":\"CA1\",\"date_created\":\"created\"}")
                    .respond(201, "{\"sid\":\"ZY1\",\"account_sid\":\"" + ACCOUNT
                            + "\",\"call_sid\":\"CA1\",\"date_created\":\"created\",\"uri\":\"/subscription\"}")
                    .respond(204, "");
            VoicemlClient client = mock.client(0);

            UserDefinedMessage message = client.calls().sendUserDefinedMessage("CA1",
                    CreateUserDefinedMessageRequest.builder().content("hello").idempotencyKey("message-1").build());
            UserDefinedMessageSubscription subscription = client.calls().createUserDefinedMessageSubscription(
                    "CA1",
                    CreateUserDefinedMessageSubscriptionRequest.builder()
                            .callback("https://example.com/hook")
                            .method("POST")
                            .idempotencyKey("subscription-1")
                            .build());
            client.calls().deleteUserDefinedMessageSubscription("CA1", "ZY1");

            assertThat(message.getSid()).isEqualTo("KX1");
            assertThat(subscription.getSid()).isEqualTo("ZY1");
            assertThat(subscription.getCallSid()).isEqualTo("CA1");
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "POST " + A + "/Calls/CA1/UserDefinedMessages.json",
                    "POST " + A + "/Calls/CA1/UserDefinedMessageSubscriptions.json",
                    "DELETE " + A + "/Calls/CA1/UserDefinedMessageSubscriptions/ZY1.json");
            assertThat(mock.requests.get(0).body).isEqualTo("Content=hello&IdempotencyKey=message-1");
            assertThat(mock.requests.get(1).body).isEqualTo(
                    "Callback=https%3A%2F%2Fexample.com%2Fhook&Method=POST&IdempotencyKey=subscription-1");
        }
    }

    @Test
    void sipDomainTransferAndRecordingSettings() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"SD1\",\"domain_name\":\"edge.example.com\","
                            + "\"transfer_caller_id\":\"+1444\",\"transfer_mode\":\"client\"}")
                    .respond(200, "{\"mode\":\"do-not-record\",\"trim\":\"do-not-trim\"}")
                    .respond(200, "{\"mode\":\"record-from-answer-dual\",\"trim\":\"trim-silence\"}")
                    .respond(200, "{\"sid\":\"SD1\",\"transfer_caller_id\":\"+1555\",\"transfer_mode\":\"pstn\"}");
            VoicemlClient client = mock.client(0);

            SipDomain created = client.sip().domains().create(CreateSipDomainRequest.builder()
                    .domainName("edge.example.com").transferCallerId("+1444").transferMode("client").build());
            SipDomainRecording fetched = client.sip().domains().fetchRecording("SD1");
            SipDomainRecording updatedRecording = client.sip().domains().updateRecording("SD1",
                    UpdateSipDomainRecordingRequest.builder()
                            .mode("record-from-answer-dual").trim("trim-silence").build());
            SipDomain updated = client.sip().domains().update("SD1", UpdateSipDomainRequest.builder()
                    .transferCallerId("+1555").transferMode("pstn").build());

            assertThat(created.getTransferCallerId()).isEqualTo("+1444");
            assertThat(created.getTransferMode()).isEqualTo("client");
            assertThat(fetched.getMode()).isEqualTo("do-not-record");
            assertThat(updatedRecording.getMode()).isEqualTo("record-from-answer-dual");
            assertThat(updatedRecording.getTrim()).isEqualTo("trim-silence");
            assertThat(updated.getTransferCallerId()).isEqualTo("+1555");
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "POST " + A + "/SIP/Domains.json",
                    "GET " + A + "/SIP/Domains/SD1/Recording.json",
                    "POST " + A + "/SIP/Domains/SD1/Recording.json",
                    "POST " + A + "/SIP/Domains/SD1.json");
            assertThat(mock.requests.get(0).body).isEqualTo(
                    "DomainName=edge.example.com&TransferCallerId=%2B1444&TransferMode=client");
            assertThat(mock.requests.get(2).body).isEqualTo("Mode=record-from-answer-dual&Trim=trim-silence");
            assertThat(mock.requests.get(3).body).isEqualTo("TransferCallerId=%2B1555&TransferMode=pstn");
        }
    }

    @Test
    void authMappingsUseTheContentsEnvelope() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(200, "{\"contents\":[{\"sid\":\"CL1\",\"account_sid\":\"" + ACCOUNT
                            + "\",\"friendly_name\":\"credentials\"}],\"page\":0,\"page_size\":50,\"uri\":\"/auth\"}")
                    .respond(201, "{\"sid\":\"CL1\",\"account_sid\":\"" + ACCOUNT
                            + "\",\"friendly_name\":\"credentials\",\"date_created\":\"created\","
                            + "\"date_updated\":\"updated\"}")
                    .respond(200, "{\"sid\":\"CL1\",\"account_sid\":\"" + ACCOUNT
                            + "\",\"friendly_name\":\"credentials\",\"date_created\":\"created\","
                            + "\"date_updated\":\"updated\"}");
            VoicemlClient client = mock.client(0);

            SipAuthDomainMappingList list = client.sip().domains().listAuthCallsCredentialListMappings("SD1", null);
            SipAuthDomainMapping created = client.sip().domains().createAuthCallsCredentialListMapping(
                    "SD1", null);
            SipAuthDomainMapping fetched = client.sip().domains().fetchAuthCallsCredentialListMapping("SD1", "CL1");

            assertThat(list.getContents()).hasSize(1);
            assertThat(list.getContents().get(0).getSid()).isEqualTo("CL1");
            assertThat(created.getFriendlyName()).isEqualTo("credentials");
            assertThat(fetched.getAccountSid()).isEqualTo(ACCOUNT);
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "GET " + A + "/SIP/Domains/SD1/Auth/Calls/CredentialListMappings.json",
                    "POST " + A + "/SIP/Domains/SD1/Auth/Calls/CredentialListMappings.json",
                    "GET " + A + "/SIP/Domains/SD1/Auth/Calls/CredentialListMappings/CL1.json");
        }
    }

    @Test
    void dialingPermissionsCountriesPrefixesAndBulkUpdate() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            String country = "{\"continent\":\"Europe\",\"country_codes\":[\"44\"],"
                    + "\"high_risk_special_numbers_enabled\":false,"
                    + "\"high_risk_tollfraud_numbers_enabled\":true,\"iso_code\":\"GB\","
                    + "\"links\":{\"highrisk_special_prefixes\":\"/prefixes\"},"
                    + "\"low_risk_numbers_enabled\":true,\"name\":\"United Kingdom\",\"url\":\"/countries/GB\"}";
            mock.respond(200, "{\"content\":[" + country + "],\"meta\":{\"page\":0,\"page_size\":50,\"key\":\"content\"}}")
                    .respond(200, country)
                    .respond(200, "{\"content\":[{\"prefix\":\"+44123\"}],"
                            + "\"meta\":{\"page\":0,\"page_size\":50,\"key\":\"content\"}}")
                    .respond(201, "{\"update_count\":1,\"update_request\":\"accepted\"}");
            VoicemlClient client = mock.client(0);

            VoiceV1DialingPermissionsCountryList list = client.voiceV1().dialingPermissions().countries().list(
                    ListVoiceV1DialingPermissionsCountriesParams.builder()
                            .isoCode("GB")
                            .continent("Europe")
                            .countryCode("+44")
                            .lowRiskNumbersEnabled("true")
                            .highRiskSpecialNumbersEnabled("false")
                            .highRiskTollfraudNumbersEnabled("true")
                            .pageSize(25)
                            .page(2)
                            .pageToken("next token")
                            .build());
            VoiceV1DialingPermissionsCountry fetched = client.voiceV1().dialingPermissions().countries().fetch("GB");
            VoiceV1DialingPermissionsHrsPrefixList prefixes = client.voiceV1().dialingPermissions().countries()
                    .highRiskSpecialPrefixes("GB")
                    .list(ListPageParams.builder().page(1).pageSize(10).pageToken("prefix token").build());
            VoiceV1DialingPermissionsCountryBulkUpdate bulk = client.voiceV1().dialingPermissions()
                    .bulkCountryUpdates().create(CreateVoiceV1DialingPermissionsBulkCountryUpdateRequest.builder()
                            .updateRequest("[{\"iso_code\":\"GB\",\"low_risk_numbers_enabled\":true}]")
                            .build());

            assertThat(list.getContent()).hasSize(1);
            assertThat(list.getContent().get(0).getIsoCode()).isEqualTo("GB");
            assertThat(fetched.getCountryCodes()).containsExactly("44");
            assertThat(fetched.getLinks()).containsEntry("highrisk_special_prefixes", "/prefixes");
            assertThat(prefixes.getContent().get(0).getPrefix()).isEqualTo("+44123");
            assertThat(bulk.getUpdateCount()).isEqualTo(1);
            assertThat(bulk.getUpdateRequest()).isEqualTo("accepted");
            assertThat(mock.requests).extracting(r -> r.method + " " + r.rawPath).containsExactly(
                    "GET /v1/DialingPermissions/Countries",
                    "GET /v1/DialingPermissions/Countries/GB",
                    "GET /v1/DialingPermissions/Countries/GB/HighRiskSpecialPrefixes",
                    "POST /v1/DialingPermissions/BulkCountryUpdates");
            assertThat(mock.requests.get(0).rawQuery).isEqualTo(
                    "IsoCode=GB&Continent=Europe&CountryCode=%2B44&LowRiskNumbersEnabled=true"
                            + "&HighRiskSpecialNumbersEnabled=false&HighRiskTollfraudNumbersEnabled=true"
                            + "&PageSize=25&Page=2&PageToken=next+token");
            assertThat(mock.requests.get(2).rawQuery).isEqualTo("Page=1&PageSize=10&PageToken=prefix+token");
            assertThat(mock.requests.get(3).body).isEqualTo(
                    "UpdateRequest=%5B%7B%22iso_code%22%3A%22GB%22%2C%22low_risk_numbers_enabled%22%3Atrue%7D%5D");
        }
    }

    @Test
    void callAndParticipantCanonicalFields() throws IOException {
        try (MockHttp mock = new MockHttp()) {
            mock.respond(201, "{\"sid\":\"CA1\",\"status\":\"completed\",\"direction\":\"outbound-api\","
                            + "\"stir_verstat\":\"TN-Validation-Passed-C\"}")
                    .respond(201, "{\"call_sid\":\"CA2\",\"status\":\"connected\",\"coaching\":true,"
                            + "\"call_sid_to_coach\":\"CA1\"}")
                    .respond(200, "{\"call_sid\":\"CA2\",\"status\":\"connected\",\"coaching\":false,"
                            + "\"call_sid_to_coach\":\"CA1\"}");
            VoicemlClient client = mock.client(0);

            Call call = client.calls().create(CreateCallRequest.builder()
                    .to("+1555").from("+1666").callerDisplayName("Alice")
                    .clientNotificationUrl("https://example.com/notify").build());
            Participant created = client.conferences().createParticipant("CF1", CreateParticipantRequest.builder()
                    .from("+1666").to("+1555").callSidToCoach("CA1")
                    .clientNotificationUrl("https://example.com/notify").coaching(true).timeLimit(30).build());
            Participant updated = client.conferences().updateParticipant("CF1", "CA2",
                    UpdateParticipantRequest.builder().callSidToCoach("CA1").coaching(false).build());

            assertThat(call.getStirVerstat()).isEqualTo("TN-Validation-Passed-C");
            assertThat(created.getCoaching()).isTrue();
            assertThat(created.getCallSidToCoach()).isEqualTo("CA1");
            assertThat(updated.getCoaching()).isFalse();
            assertThat(mock.requests.get(0).body).isEqualTo(
                    "To=%2B1555&From=%2B1666&CallerDisplayName=Alice"
                            + "&ClientNotificationUrl=https%3A%2F%2Fexample.com%2Fnotify");
            assertThat(mock.requests.get(1).body).isEqualTo(
                    "From=%2B1666&To=%2B1555&CallSidToCoach=CA1"
                            + "&ClientNotificationUrl=https%3A%2F%2Fexample.com%2Fnotify&Coaching=true&TimeLimit=30");
            assertThat(mock.requests.get(2).body).isEqualTo("CallSidToCoach=CA1&Coaching=false");
        }
    }
}
