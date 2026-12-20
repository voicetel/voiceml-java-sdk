package com.voicetel.voiceml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voicetel.voiceml.models.Application;
import com.voicetel.voiceml.models.ApplicationList;
import com.voicetel.voiceml.models.Call;
import com.voicetel.voiceml.models.CallEvent;
import com.voicetel.voiceml.models.CallList;
import com.voicetel.voiceml.models.CallPayment;
import com.voicetel.voiceml.models.CallTranscription;
import com.voicetel.voiceml.models.Conference;
import com.voicetel.voiceml.models.ConferenceList;
import com.voicetel.voiceml.models.EventsList;
import com.voicetel.voiceml.models.IncomingPhoneNumber;
import com.voicetel.voiceml.models.IncomingPhoneNumberList;
import com.voicetel.voiceml.models.Message;
import com.voicetel.voiceml.models.MessageList;
import com.voicetel.voiceml.models.Participant;
import com.voicetel.voiceml.models.ParticipantList;
import com.voicetel.voiceml.models.Queue;
import com.voicetel.voiceml.models.QueueList;
import com.voicetel.voiceml.models.QueueMember;
import com.voicetel.voiceml.models.QueueMemberList;
import com.voicetel.voiceml.models.Recording;
import com.voicetel.voiceml.models.RecordingList;
import com.voicetel.voiceml.models.SipCredential;
import com.voicetel.voiceml.models.SipCredentialList;
import com.voicetel.voiceml.models.SipCredentialListList;
import com.voicetel.voiceml.models.SipCredentialListMappingList;
import com.voicetel.voiceml.models.SipCredentialListPage;
import com.voicetel.voiceml.models.SipDomain;
import com.voicetel.voiceml.models.SipDomainList;
import com.voicetel.voiceml.models.SipDomainMapping;
import com.voicetel.voiceml.models.SipIpAccessControlList;
import com.voicetel.voiceml.models.SipIpAccessControlListList;
import com.voicetel.voiceml.models.SipIpAccessControlListMappingList;
import com.voicetel.voiceml.models.SipIpAddress;
import com.voicetel.voiceml.models.SipIpAddressList;
import com.voicetel.voiceml.models.SiprecSession;
import com.voicetel.voiceml.models.Stream;
import com.voicetel.voiceml.models.Key;
import com.voicetel.voiceml.models.KeyList;
import com.voicetel.voiceml.models.MessageFeedback;
import com.voicetel.voiceml.models.NewKey;
import com.voicetel.voiceml.models.Notification;
import com.voicetel.voiceml.models.NotificationsList;
import com.voicetel.voiceml.models.SipAuthDomainMapping;
import com.voicetel.voiceml.models.SipAuthDomainMappingList;
import com.voicetel.voiceml.models.UsageRecord;
import com.voicetel.voiceml.models.UsageRecordList;
import com.voicetel.voiceml.models.UserDefinedMessage;
import com.voicetel.voiceml.models.UserDefinedMessageSubscription;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Fixture-corpus conformance tests: decode each canonical response example of a private fixture
 * corpus into the matching SDK model.
 *
 * <p><b>Skipped (reported as skipped, with the reason) unless {@code VOICEML_CONFORMANCE_FIXTURES}
 * points at the corpus.</b> The corpus is not public, so CI does not set it; the spec-driven
 * {@code contract.SpecContractTest} covers every operation and response schema of the public spec
 * on every run. If deserialisation fails (wrong primitive type, malformed JSON) or a key-field
 * assert trips, the SDK model has drifted: fix the SDK, not the fixture.
 *
 * <p>Resources without a dedicated assertion below decode into a generic {@link JsonNode} and are
 * checked for their documented top-level fields.
 *
 * <p>Run:
 * <pre>
 *   VOICEML_CONFORMANCE_FIXTURES=/path/to/fixtures mvn test -Dtest=ConformanceTest
 * </pre>
 */
class ConformanceTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final String FIXTURES_ENV = "VOICEML_CONFORMANCE_FIXTURES";

    private static final class ErrorExpectation {
        private final int status;
        private final int code;
        private final String message;
        private final String moreInfo;
        private final Map<String, String> headers;

        private ErrorExpectation(int status, int code, String message, String moreInfo,
                Map<String, String> headers) {
            this.status = status;
            this.code = code;
            this.message = message;
            this.moreInfo = moreInfo;
            this.headers = headers;
        }
    }

    private static ErrorExpectation expectedError(int status, int code, String message,
            String moreInfo, String contentType) {
        return new ErrorExpectation(status, code, message, moreInfo,
                Map.of("Content-Type", contentType));
    }

    private static Map<String, ErrorExpectation> errorFixtures() {
        Map<String, ErrorExpectation> out = new HashMap<>();
        out.put("ListCall/validationAfterSid", expectedError(400, 20001,
                "The CallSid you supplied for AfterSid is invalid: garbage",
                "https://www.twilio.com/docs/errors/20001", "application/json;charset=utf-8"));
        out.put("ListCall/authenticationMissing", new ErrorExpectation(401, 20003,
                "Authentication Error - No credentials provided",
                "https://www.twilio.com/docs/errors/20003", Map.of(
                        "Content-Type", "application/json",
                        "WWW-Authenticate", "Basic realm=\"Twilio API\"",
                        "X-Twilio-Error-Code", "20003")));
        out.put("CreateParticipant/conflictWhisperParticipantMissing", expectedError(409, 16028,
                "Participant to be whispered is not present in the conference",
                "https://www.twilio.com/docs/errors/16028", "application/json;charset=utf-8"));
        out.put("voice.v1.ipRecords.create/authorizationClaimRefused", expectedError(403, 20003,
                "Not authorized to claim the specified IP address or CIDR block",
                "https://www.twilio.com/docs/errors/20003", "application/json;charset=utf-8"));
        out.put("FetchRecording/notFound", expectedError(404, 20404,
                "The requested resource /2010-04-01/Accounts/<account>/Recordings/<RE#1>.json was not found",
                "https://www.twilio.com/docs/errors/20404", "application/json;charset=utf-8"));
        return out;
    }

    private static final Map<String, ErrorExpectation> ERROR_FIXTURES = errorFixtures();

    @TestFactory
    @EnabledIfEnvironmentVariable(named = FIXTURES_ENV, matches = ".+",
            disabledReason = FIXTURES_ENV + " is not set (private fixture corpus); "
                    + "contract.SpecContractTest covers the public spec")
    Iterable<DynamicTest> twilioFixtureConformance() throws Exception {
        String root = System.getenv(FIXTURES_ENV);
        Path indexPath = Paths.get(root, "index.json");
        assertThat(indexPath).as(FIXTURES_ENV + " is set but has no index.json").exists();

        JsonNode entries = MAPPER.readTree(indexPath.toFile());
        int errorCount = 0;
        for (JsonNode entry : entries) {
            if (entry.path("status").asInt() >= 400) {
                errorCount++;
            }
        }
        assertThat(errorCount).as("error fixture count").isEqualTo(ERROR_FIXTURES.size());

        List<DynamicTest> tests = new ArrayList<>();
        for (JsonNode entry : entries) {
            String resource = entry.path("resource").asText();
            String opId = entry.path("operation_id").asText();
            String example = entry.path("example_name").asText();
            String relFile = entry.path("file").asText();
            String name = resource + "/" + opId + "/" + example;
            Path fixturePath = Paths.get(root, relFile);

            tests.add(DynamicTest.dynamicTest(name, () -> runOne(entry, fixturePath)));
        }
        return tests;
    }

    private void runError(JsonNode entry, Path fixturePath) throws Exception {
        String opId = entry.path("operation_id").asText();
        String example = entry.path("example_name").asText();
        String key = opId + "/" + example;
        ErrorExpectation expected = ERROR_FIXTURES.get(key);
        if (expected == null) {
            throw new AssertionError("no error expectation mapped for " + key);
        }

        int status = entry.path("status").asInt();
        assertThat(status).as(key + " HTTP status").isEqualTo(expected.status);
        Map<String, String> headers = new HashMap<>();
        entry.path("headers").properties().forEach(field ->
                headers.put(field.getKey(), field.getValue().asText()));
        assertThat(headers).as(key + " semantic headers").isEqualTo(expected.headers);

        JsonNode body = MAPPER.readTree(fixturePath.toFile());
        assertThat(body.size()).as(key + " error envelope field count").isEqualTo(4);
        assertThat(body.path("status").asInt()).as(key + " body status").isEqualTo(expected.status);
        assertThat(body.path("code").asInt()).as(key + " error code").isEqualTo(expected.code);
        assertThat(body.path("message").asText()).as(key + " error message").isEqualTo(expected.message);
        assertThat(body.path("more_info").asText()).as(key + " more_info").isEqualTo(expected.moreInfo);
    }

    private void runOne(JsonNode entry, Path fixturePath) throws Exception {
        String opId = entry.path("operation_id").asText();
        if (entry.path("status").asInt() >= 400) {
            runError(entry, fixturePath);
            return;
        }
        byte[] body = Files.readAllBytes(fixturePath);
        switch (opId) {
            case "CreateCall":
            case "FetchCall":
            case "UpdateCall": {
                Call v = MAPPER.readValue(body, Call.class);
                assertThat(v.getSid()).as("Call.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("Call.account_sid").isNotEmpty();
                break;
            }
            case "ListCall": {
                CallList v = MAPPER.readValue(body, CallList.class);
                assertThat(v.getUri()).as("CallList.uri (Twilio sets on every list)").isNotEmpty();
                break;
            }
            case "FetchConference":
            case "UpdateConference": {
                Conference v = MAPPER.readValue(body, Conference.class);
                assertThat(v.getSid()).as("Conference.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("Conference.account_sid").isNotEmpty();
                break;
            }
            case "ListConference": {
                ConferenceList v = MAPPER.readValue(body, ConferenceList.class);
                assertThat(v.getUri()).as("ConferenceList.uri").isNotEmpty();
                break;
            }
            case "CreateParticipant":
            case "FetchParticipant":
            case "UpdateParticipant": {
                Participant v = MAPPER.readValue(body, Participant.class);
                assertThat(v.getCallSid()).as("Participant.call_sid").isNotEmpty();
                assertThat(v.getConferenceSid()).as("Participant.conference_sid").isNotEmpty();
                break;
            }
            case "ListParticipant": {
                ParticipantList v = MAPPER.readValue(body, ParticipantList.class);
                assertThat(v.getUri()).as("ParticipantList.uri").isNotEmpty();
                break;
            }
            case "CreateQueue":
            case "FetchQueue":
            case "UpdateQueue": {
                Queue v = MAPPER.readValue(body, Queue.class);
                assertThat(v.getSid()).as("Queue.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("Queue.account_sid").isNotEmpty();
                break;
            }
            case "ListQueue": {
                QueueList v = MAPPER.readValue(body, QueueList.class);
                assertThat(v.getUri()).as("QueueList.uri").isNotEmpty();
                break;
            }
            case "FetchMember":
            case "UpdateMember": {
                QueueMember v = MAPPER.readValue(body, QueueMember.class);
                assertThat(v.getCallSid()).as("QueueMember.call_sid").isNotEmpty();
                break;
            }
            case "ListMember": {
                QueueMemberList v = MAPPER.readValue(body, QueueMemberList.class);
                assertThat(v.getUri()).as("QueueMemberList.uri").isNotEmpty();
                break;
            }
            case "CreateApplication":
            case "FetchApplication":
            case "UpdateApplication": {
                Application v = MAPPER.readValue(body, Application.class);
                assertThat(v.getSid()).as("Application.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("Application.account_sid").isNotEmpty();
                break;
            }
            case "ListApplication": {
                ApplicationList v = MAPPER.readValue(body, ApplicationList.class);
                assertThat(v.getUri()).as("ApplicationList.uri").isNotEmpty();
                break;
            }
            case "CreateCallRecording":
            case "FetchCallRecording":
            case "UpdateCallRecording":
            case "FetchRecording":
            case "FetchConferenceRecording":
            case "UpdateConferenceRecording": {
                Recording v = MAPPER.readValue(body, Recording.class);
                assertThat(v.getSid()).as("Recording.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("Recording.account_sid").isNotEmpty();
                break;
            }
            case "ListCallRecording":
            case "ListRecording":
            case "ListConferenceRecording": {
                RecordingList v = MAPPER.readValue(body, RecordingList.class);
                assertThat(v.getUri()).as("RecordingList.uri").isNotEmpty();
                break;
            }
            case "CreateIncomingPhoneNumber":
            case "CreateIncomingPhoneNumberLocal":
            case "CreateIncomingPhoneNumberMobile":
            case "CreateIncomingPhoneNumberTollFree":
            case "FetchIncomingPhoneNumber":
            case "UpdateIncomingPhoneNumber": {
                IncomingPhoneNumber v = MAPPER.readValue(body, IncomingPhoneNumber.class);
                assertThat(v.getSid()).as("IncomingPhoneNumber.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("IncomingPhoneNumber.account_sid").isNotEmpty();
                break;
            }
            case "ListIncomingPhoneNumber":
            case "ListIncomingPhoneNumberLocal":
            case "ListIncomingPhoneNumberMobile":
            case "ListIncomingPhoneNumberTollFree": {
                IncomingPhoneNumberList v = MAPPER.readValue(body, IncomingPhoneNumberList.class);
                assertThat(v.getUri()).as("IncomingPhoneNumberList.uri").isNotEmpty();
                break;
            }
            case "CreateStream":
            case "UpdateStream": {
                // api_version is optional on the Update/Create response (Twilio's
                // documented examples omit it); only sid/account_sid/call_sid asserted.
                Stream v = MAPPER.readValue(body, Stream.class);
                assertThat(v.getSid()).as("Stream.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("Stream.account_sid").isNotEmpty();
                assertThat(v.getCallSid()).as("Stream.call_sid").isNotEmpty();
                break;
            }
            case "CreateSiprec":
            case "UpdateSiprec": {
                SiprecSession v = MAPPER.readValue(body, SiprecSession.class);
                assertThat(v.getSid()).as("SiprecSession.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SiprecSession.account_sid").isNotEmpty();
                assertThat(v.getCallSid()).as("SiprecSession.call_sid").isNotEmpty();
                break;
            }
            case "CreateMessage":
            case "FetchMessage":
            case "UpdateMessage": {
                Message v = MAPPER.readValue(body, Message.class);
                assertThat(v.getSid()).as("Message.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("Message.account_sid").isNotEmpty();
                break;
            }
            case "ListMessage": {
                MessageList v = MAPPER.readValue(body, MessageList.class);
                assertThat(v.getUri()).as("MessageList.uri").isNotEmpty();
                break;
            }
            case "CreateRealtimeTranscription":
            case "UpdateRealtimeTranscription": {
                CallTranscription v = MAPPER.readValue(body, CallTranscription.class);
                assertThat(v.getSid()).as("CallTranscription.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("CallTranscription.account_sid").isNotEmpty();
                assertThat(v.getCallSid()).as("CallTranscription.call_sid").isNotEmpty();
                break;
            }
            case "CreatePayments":
            case "UpdatePayments": {
                CallPayment v = MAPPER.readValue(body, CallPayment.class);
                assertThat(v.getSid()).as("CallPayment.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("CallPayment.account_sid").isNotEmpty();
                assertThat(v.getCallSid()).as("CallPayment.call_sid").isNotEmpty();
                break;
            }

            // ---------- SIP Domains ----------
            case "CreateSipDomain":
            case "FetchSipDomain":
            case "UpdateSipDomain": {
                SipDomain v = MAPPER.readValue(body, SipDomain.class);
                assertThat(v.getSid()).as("SipDomain.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipDomain.account_sid").isNotEmpty();
                assertThat(v.getDomainName()).as("SipDomain.domain_name").isNotEmpty();
                break;
            }
            case "ListSipDomain": {
                SipDomainList v = MAPPER.readValue(body, SipDomainList.class);
                assertThat(v.getUri()).as("SipDomainList.uri").isNotEmpty();
                break;
            }

            // ---------- SIP CredentialLists ----------
            case "CreateSipCredentialList":
            case "FetchSipCredentialList":
            case "UpdateSipCredentialList": {
                SipCredentialList v = MAPPER.readValue(body, SipCredentialList.class);
                assertThat(v.getSid()).as("SipCredentialList.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipCredentialList.account_sid").isNotEmpty();
                break;
            }
            case "ListSipCredentialList": {
                SipCredentialListList v = MAPPER.readValue(body, SipCredentialListList.class);
                assertThat(v.getUri()).as("SipCredentialListList.uri").isNotEmpty();
                break;
            }

            // ---------- SIP Credentials (inside a CredentialList) ----------
            case "CreateSipCredential":
            case "FetchSipCredential":
            case "UpdateSipCredential": {
                SipCredential v = MAPPER.readValue(body, SipCredential.class);
                assertThat(v.getSid()).as("SipCredential.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipCredential.account_sid").isNotEmpty();
                assertThat(v.getCredentialListSid()).as("SipCredential.credential_list_sid").isNotEmpty();
                break;
            }
            case "ListSipCredential": {
                SipCredentialListPage v = MAPPER.readValue(body, SipCredentialListPage.class);
                assertThat(v.getUri()).as("SipCredentialListPage.uri").isNotEmpty();
                break;
            }

            // ---------- SIP IpAccessControlLists ----------
            case "CreateSipIpAccessControlList":
            case "FetchSipIpAccessControlList":
            case "UpdateSipIpAccessControlList": {
                SipIpAccessControlList v = MAPPER.readValue(body, SipIpAccessControlList.class);
                assertThat(v.getSid()).as("SipIpAccessControlList.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipIpAccessControlList.account_sid").isNotEmpty();
                break;
            }
            case "ListSipIpAccessControlList": {
                SipIpAccessControlListList v = MAPPER.readValue(body, SipIpAccessControlListList.class);
                assertThat(v.getUri()).as("SipIpAccessControlListList.uri").isNotEmpty();
                break;
            }

            // ---------- SIP IpAddresses (inside an IpAccessControlList) ----------
            case "CreateSipIpAddress":
            case "FetchSipIpAddress":
            case "UpdateSipIpAddress": {
                SipIpAddress v = MAPPER.readValue(body, SipIpAddress.class);
                assertThat(v.getSid()).as("SipIpAddress.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipIpAddress.account_sid").isNotEmpty();
                assertThat(v.getIpAddress()).as("SipIpAddress.ip_address").isNotEmpty();
                break;
            }
            case "ListSipIpAddress": {
                SipIpAddressList v = MAPPER.readValue(body, SipIpAddressList.class);
                assertThat(v.getUri()).as("SipIpAddressList.uri").isNotEmpty();
                break;
            }

            // ---------- SIP CredentialListMappings (historical /Domains/{SD}/CredentialListMappings) ----------
            case "CreateSipCredentialListMapping":
            case "FetchSipCredentialListMapping": {
                SipDomainMapping v = MAPPER.readValue(body, SipDomainMapping.class);
                assertThat(v.getSid()).as("SipDomainMapping.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipDomainMapping.account_sid").isNotEmpty();
                break;
            }
            case "ListSipCredentialListMapping": {
                SipCredentialListMappingList v = MAPPER.readValue(body, SipCredentialListMappingList.class);
                assertThat(v.getUri()).as("SipCredentialListMappingList.uri").isNotEmpty();
                break;
            }

            // ---------- SIP IpAccessControlListMappings (historical /Domains/{SD}/IpAccessControlListMappings) ----------
            case "CreateSipIpAccessControlListMapping":
            case "FetchSipIpAccessControlListMapping": {
                SipDomainMapping v = MAPPER.readValue(body, SipDomainMapping.class);
                assertThat(v.getSid()).as("SipDomainMapping.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipDomainMapping.account_sid").isNotEmpty();
                break;
            }
            case "ListSipIpAccessControlListMapping": {
                SipIpAccessControlListMappingList v = MAPPER.readValue(body, SipIpAccessControlListMappingList.class);
                assertThat(v.getUri()).as("SipIpAccessControlListMappingList.uri").isNotEmpty();
                break;
            }

            // ---------- SIP Auth/Calls + Auth/Registrations mappings (v0.8 split surfaces) ----------
            // The Twilio Auth-namespaced mapping fixtures omit domain_sid on the
            // Create/Fetch response (the binding is implicit in the URL path);
            // assert only the universally-present sid + account_sid.
            case "CreateSipAuthCallsCredentialListMapping":
            case "FetchSipAuthCallsCredentialListMapping":
            case "CreateSipAuthCallsIpAccessControlListMapping":
            case "FetchSipAuthCallsIpAccessControlListMapping":
            case "CreateSipAuthRegistrationsCredentialListMapping":
            case "FetchSipAuthRegistrationsCredentialListMapping": {
                SipAuthDomainMapping v = MAPPER.readValue(body, SipAuthDomainMapping.class);
                assertThat(v.getSid()).as("SipAuthDomainMapping.sid (" + opId + ")").isNotEmpty();
                assertThat(v.getAccountSid()).as("SipAuthDomainMapping.account_sid (" + opId + ")").isNotEmpty();
                break;
            }
            case "ListSipAuthCallsCredentialListMapping":
            case "ListSipAuthCallsIpAccessControlListMapping":
            case "ListSipAuthRegistrationsCredentialListMapping": {
                SipAuthDomainMappingList v = MAPPER.readValue(body, SipAuthDomainMappingList.class);
                assertThat(v.getUri()).as("SipAuthDomainMappingList.uri (" + opId + ")").isNotEmpty();
                assertThat(v.getContents()).as("SipAuthDomainMappingList.contents (" + opId + ")").isNotNull();
                break;
            }

            case "CreateNewKey": {
                NewKey v = MAPPER.readValue(body, NewKey.class);
                assertThat(v.getSid()).as("NewKey.sid").isNotEmpty();
                assertThat(v.getFriendlyName()).as("NewKey.friendly_name").isNotEmpty();
                assertThat(v.getDateCreated()).as("NewKey.date_created").isNotEmpty();
                assertThat(v.getDateUpdated()).as("NewKey.date_updated").isNotEmpty();
                assertThat(v.getSecret()).as("NewKey.secret").isNotEmpty();
                break;
            }
            case "FetchKey":
            case "UpdateKey": {
                Key v = MAPPER.readValue(body, Key.class);
                assertThat(v.getSid()).as("Key.sid (" + opId + ")").isNotEmpty();
                assertThat(v.getFriendlyName()).as("Key.friendly_name (" + opId + ")").isNotEmpty();
                assertThat(v.getDateCreated()).as("Key.date_created (" + opId + ")").isNotEmpty();
                assertThat(v.getDateUpdated()).as("Key.date_updated (" + opId + ")").isNotEmpty();
                break;
            }
            case "ListKey": {
                KeyList v = MAPPER.readValue(body, KeyList.class);
                assertThat(v.getUri()).as("KeyList.uri").isNotEmpty();
                assertThat(v.getKeys()).as("KeyList.keys").isNotNull();
                if (entry.path("example_name").asText().equals("readFull")) {
                    assertThat(v.getKeys()).hasSize(1);
                    assertThat(v.getKeys().get(0).getSid()).as("KeyList.keys[0].sid").isNotEmpty();
                    assertThat(v.getKeys().get(0).getFriendlyName())
                            .as("KeyList.keys[0].friendly_name").isNotEmpty();
                }
                break;
            }
            case "CreateMessageFeedback": {
                MessageFeedback v = MAPPER.readValue(body, MessageFeedback.class);
                assertThat(v.getAccountSid()).as("MessageFeedback.account_sid").isNotEmpty();
                assertThat(v.getMessageSid()).as("MessageFeedback.message_sid").isNotEmpty();
                assertThat(v.getOutcome()).as("MessageFeedback.outcome").isNotEmpty();
                assertThat(v.getDateCreated()).as("MessageFeedback.date_created").isNotEmpty();
                assertThat(v.getDateUpdated()).as("MessageFeedback.date_updated").isNotEmpty();
                assertThat(v.getUri()).as("MessageFeedback.uri").isNotEmpty();
                break;
            }
            case "CreateUserDefinedMessageSubscription": {
                UserDefinedMessageSubscription v = MAPPER.readValue(body, UserDefinedMessageSubscription.class);
                assertThat(v.getSid()).as("UserDefinedMessageSubscription.sid").isNotEmpty();
                assertThat(v.getAccountSid()).as("UserDefinedMessageSubscription.account_sid").isNotEmpty();
                assertThat(v.getCallSid()).as("UserDefinedMessageSubscription.call_sid").isNotEmpty();
                assertThat(v.getDateCreated()).as("UserDefinedMessageSubscription.date_created").isNotEmpty();
                assertThat(v.getUri()).as("UserDefinedMessageSubscription.uri").isNotEmpty();
                break;
            }
            case "ListUsageRecord":
            case "ListUsageRecordAllTime":
            case "ListUsageRecordDaily":
            case "ListUsageRecordLastMonth":
            case "ListUsageRecordMonthly":
            case "ListUsageRecordThisMonth":
            case "ListUsageRecordToday":
            case "ListUsageRecordYearly":
            case "ListUsageRecordYesterday": {
                UsageRecordList v = MAPPER.readValue(body, UsageRecordList.class);
                assertThat(v.getUri()).as("UsageRecordList.uri (" + opId + ")").isNotEmpty();
                assertThat(v.getUsageRecords()).as("UsageRecordList.usage_records (" + opId + ")").isNotNull();
                JsonNode expectedRecords = MAPPER.readTree(body).path("usage_records");
                assertThat(v.getUsageRecords()).hasSize(expectedRecords.size());
                for (int i = 0; i < expectedRecords.size(); i++) {
                    UsageRecord record = v.getUsageRecords().get(i);
                    JsonNode expectedCategory = expectedRecords.get(i).path("category");
                    if (expectedCategory.isNull()) {
                        assertThat(record.getCategory())
                                .as("UsageRecord.category (" + opId + ", row " + i + ")").isNull();
                    } else {
                        assertThat(record.getCategory())
                                .as("UsageRecord.category (" + opId + ", row " + i + ")")
                                .isEqualTo(expectedCategory.asText());
                    }
                }
                if (entry.path("example_name").asText().equals("readFull")) {
                    assertThat(v.getUsageRecords()).hasSize(1);
                    assertThat(v.getUsageRecords().get(0).getAccountSid())
                            .as("UsageRecord.account_sid (" + opId + ")").isNotEmpty();
                    assertThat(v.getUsageRecords().get(0).getCategory())
                            .as("UsageRecord.category (" + opId + ")").isNotEmpty();
                    assertThat(v.getUsageRecords().get(0).getUri())
                            .as("UsageRecord.uri (" + opId + ")").isNotEmpty();
                    assertThat(v.getUsageRecords().get(0).getSubresourceUris())
                            .as("UsageRecord.subresource_uris (" + opId + ")").isNotNull();
                }
                break;
            }

            case "ListCallEvent": {
                EventsList v = MAPPER.readValue(body, EventsList.class);
                JsonNode expected = MAPPER.readTree(body);
                assertThat(v.getUri()).as("EventsList.uri").isNotEmpty();
                assertThat(v.getEvents()).as("EventsList.events")
                        .hasSize(expected.path("events").size());
                for (int i = 0; i < expected.path("events").size(); i++) {
                    JsonNode expectedEvent = expected.path("events").get(i);
                    CallEvent event = v.getEvents().get(i);
                    assertThat(event.getRequest()).as("CallEvent.request (" + opId + ", row " + i + ")")
                            .isNotNull();
                    assertThat(event.getRequest().getMethod()).as("CallEvent.request.method (" + opId + ")")
                            .isEqualTo(expectedEvent.path("request").path("method").asText());
                    assertThat(event.getResponse()).as("CallEvent.response (" + opId + ", row " + i + ")")
                            .isNotNull();
                    assertThat(event.getResponse().getResponseCode()).as("CallEvent.response.response_code")
                            .isEqualTo(expectedEvent.path("response").path("response_code").asInt());
                }
                break;
            }
            case "ListCallNotification":
            case "ListNotification": {
                NotificationsList v = MAPPER.readValue(body, NotificationsList.class);
                JsonNode expected = MAPPER.readTree(body);
                assertThat(v.getUri()).as("NotificationsList.uri (" + opId + ")").isNotEmpty();
                assertThat(v.getNotifications()).as("NotificationsList.notifications (" + opId + ")")
                        .hasSize(expected.path("notifications").size());
                for (int i = 0; i < expected.path("notifications").size(); i++) {
                    JsonNode expectedNotification = expected.path("notifications").get(i);
                    Notification notification = v.getNotifications().get(i);
                    assertThat(notification.getSid()).as("Notification.sid (" + opId + ")")
                            .isEqualTo(expectedNotification.path("sid").asText());
                    assertThat(notification.getAccountSid()).as("Notification.account_sid (" + opId + ")")
                            .isEqualTo(expectedNotification.path("account_sid").asText());
                    assertThat(notification.getCallSid()).as("Notification.call_sid (" + opId + ")")
                            .isEqualTo(expectedNotification.path("call_sid").asText());
                    assertThat(notification.getUri()).as("Notification.uri (" + opId + ")")
                            .isEqualTo(expectedNotification.path("uri").asText());
                }
                break;
            }
            case "FetchCallNotification":
            case "FetchNotification": {
                Notification v = MAPPER.readValue(body, Notification.class);
                JsonNode expected = MAPPER.readTree(body);
                assertThat(v.getSid()).as("Notification.sid (" + opId + ")")
                        .isEqualTo(expected.path("sid").asText());
                assertThat(v.getAccountSid()).as("Notification.account_sid (" + opId + ")")
                        .isEqualTo(expected.path("account_sid").asText());
                assertThat(v.getCallSid()).as("Notification.call_sid (" + opId + ")")
                        .isEqualTo(expected.path("call_sid").asText());
                assertThat(v.getUri()).as("Notification.uri (" + opId + ")")
                        .isEqualTo(expected.path("uri").asText());
                break;
            }
            case "CreateUserDefinedMessage": {
                UserDefinedMessage v = MAPPER.readValue(body, UserDefinedMessage.class);
                JsonNode expected = MAPPER.readTree(body);
                assertThat(v.getSid()).as("UserDefinedMessage.sid")
                        .isEqualTo(expected.path("sid").asText());
                assertThat(v.getAccountSid()).as("UserDefinedMessage.account_sid")
                        .isEqualTo(expected.path("account_sid").asText());
                assertThat(v.getCallSid()).as("UserDefinedMessage.call_sid")
                        .isEqualTo(expected.path("call_sid").asText());
                assertThat(v.getDateCreated()).as("UserDefinedMessage.date_created")
                        .isEqualTo(expected.path("date_created").asText());
                break;
            }

            // ---------- Resources not (yet) modelled as Java POJOs ----------
            // Mirrors the Go harness's `&map[string]any{}` dispatch: decode into
            // a generic JsonNode and assert presence of the Twilio-documented
            // top-level fields. Catches malformed responses + shape drift on
            // the key fields without forcing a full POJO surface for resources
            // the Java SDK doesn't expose to callers (the SDK is intentionally
            // a subset of the underlying Twilio-compatible surface).

            case "FetchAccount":
            case "UpdateAccount": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("sid").asText()).as("Account.sid").isNotEmpty();
                assertThat(v.path("status").asText()).as("Account.status").isNotEmpty();
                assertThat(v.path("uri").asText()).as("Account.uri").isNotEmpty();
                break;
            }
            case "FetchBalance": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("account_sid").asText()).as("Balance.account_sid").isNotEmpty();
                assertThat(v.path("balance").asText()).as("Balance.balance").isNotEmpty();
                assertThat(v.path("currency").asText()).as("Balance.currency").isNotEmpty();
                break;
            }
            case "FetchMedia": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("sid").asText()).as("Media.sid").isNotEmpty();
                assertThat(v.path("account_sid").asText()).as("Media.account_sid").isNotEmpty();
                assertThat(v.path("parent_sid").asText()).as("Media.parent_sid").isNotEmpty();
                assertThat(v.path("content_type").asText()).as("Media.content_type").isNotEmpty();
                break;
            }
            case "ListMedia": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("uri").asText()).as("MediaList.uri").isNotEmpty();
                assertThat(v.has("media_list")).as("MediaList.media_list (envelope key)").isTrue();
                break;
            }
            case "FetchOutgoingCallerId":
            case "UpdateOutgoingCallerId": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("sid").asText()).as("OutgoingCallerId.sid").isNotEmpty();
                assertThat(v.path("account_sid").asText()).as("OutgoingCallerId.account_sid").isNotEmpty();
                assertThat(v.path("phone_number").asText()).as("OutgoingCallerId.phone_number").isNotEmpty();
                break;
            }
            case "ListOutgoingCallerId": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("uri").asText()).as("OutgoingCallerIdList.uri").isNotEmpty();
                assertThat(v.has("outgoing_caller_ids"))
                        .as("OutgoingCallerIdList.outgoing_caller_ids (envelope key)").isTrue();
                break;
            }
            case "CreateValidationRequest": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("account_sid").asText()).as("ValidationRequest.account_sid").isNotEmpty();
                assertThat(v.path("phone_number").asText()).as("ValidationRequest.phone_number").isNotEmpty();
                assertThat(v.path("validation_code").asText()).as("ValidationRequest.validation_code").isNotEmpty();
                break;
            }
            case "FetchTranscription":
            case "FetchRecordingTranscription": {
                // Classic /Transcriptions resource (NOT the realtime CallTranscription).
                // The Java SDK doesn't currently expose this as a POJO; assert the
                // documented top-level fields via JsonNode.
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("sid").asText()).as("Transcription.sid").isNotEmpty();
                assertThat(v.path("account_sid").asText()).as("Transcription.account_sid").isNotEmpty();
                assertThat(v.path("recording_sid").asText()).as("Transcription.recording_sid").isNotEmpty();
                break;
            }
            case "ListTranscription":
            case "ListRecordingTranscription": {
                JsonNode v = MAPPER.readTree(body);
                assertThat(v.path("uri").asText()).as("TranscriptionList.uri (" + opId + ")").isNotEmpty();
                assertThat(v.has("transcriptions"))
                        .as("TranscriptionList.transcriptions (envelope key)").isTrue();
                break;
            }

            default:
                throw new AssertionError("conformance harness: no mapping for operation_id=" + opId
                        + " (fixture=" + fixturePath + "). Add an explicit mapping.");
        }
    }
}
