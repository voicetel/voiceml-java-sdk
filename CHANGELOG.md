# Changelog

All notable changes to the VoiceML Java SDK (`com.voicetel:voiceml`) are recorded here. The
format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/); versions follow
[Semantic Versioning](https://semver.org/). Earlier releases are described on the
[GitHub Releases](https://github.com/voicetel/voiceml-java-sdk/releases) page.

## [Unreleased]

### Changed

- Declare Maven 3.9.0 as the minimum build version through Maven Enforcer 3.7.0,
  eliminating version-plugin diagnostics about missing build requirements.
- Update Maven Source Plugin to 3.5.0.
- Add JDK 25 to the test matrix and correct an internal Javadoc reference flagged
  by its stricter doclint checks.

## [0.9.25] - 2027-01-02

This source-only update tracks canonical OpenAPI 0.9.25.

### Changed

- Updated the SDK version metadata and source snapshot assertions to 0.9.25.
- Synchronized the vendored public OpenAPI fixture with canonical 0.9.25
  (canonical snapshot SHA-256 `39ff1d105e50da0d04ead719b9fb1c06e90fe6fb63c8c2287df3b3fff280881e`;
  vendored fixture SHA-256 `8bbf111270a6b96bef207a575af55cb628ae8202ba4e83ef6baa8f373e0970fc`),
  covering 207 paths and 366 operations.
- The canonical `ConversationsV1ServiceWebhookConfiguration.method` schema is now nullable
  (`type: [string, null]`, enum `[GET, POST, null]`). The existing Java `String` model already
  decodes JSON null, so no runtime operation or request/response model changed.
- The canonical snapshot also contains the previously unexposed
  `meetingProvider.fetch` and `rtcTurnProvider.fetch` diagnostic reads and the
  SIP domain update `DomainName` field. They remain unexposed by this source-only
  fan-out; no runtime operation or request/response model was changed.

## [0.9.24] - 2027-01-01

This source-only update tracks canonical OpenAPI 0.9.24.

### Changed

- Updated the SDK version metadata and source snapshot assertions to 0.9.24.
- Synchronized the vendored public OpenAPI fixture with canonical 0.9.24
  (canonical snapshot SHA-256 `1b13ef740d5339fbc88f347c3b9e45e3645651fa9f03b093f019736fdc95472d`;
  vendored fixture SHA-256 `631a020674312d4bbea913a4deee2c268c16b4596fa13691756e5877dc30e2ec`),
  covering 207 paths and 366 operations. The Balance operation and field
  descriptions now reflect carrier-billing live values and the 0.00/USD
  fallback stubs.
- The canonical snapshot also contains the previously unexposed
  `meetingProvider.fetch` and `rtcTurnProvider.fetch` diagnostic reads and the
  SIP domain update `DomainName` field. They remain unexposed by this source-only
  fan-out; no runtime operation or request/response model was changed.

## [0.9.22] - 2026-12-26

This source snapshot includes the canonical 0.9.22 API changes.

### Added

- `client.sip().domains()` message-waiting counts: `fetchMessageWaiting`,
  `updateMessageWaiting` (typed `UpdateSipMessageWaitingRequest` with `NewMessages`/`OldMessages`,
  0-99999, at least one) and `deleteMessageWaiting`, with the `SipMessageWaiting` model, for
  `/2010-04-01/Accounts/{AccountSid}/SIP/Domains/{DomainSid}/MessageWaiting/{Username}.json`
  (`sip_message_waiting.*`).

### Changed

- The message-waiting `POST` does not declare `Idempotency-Key`, so
  `withIdempotencyKey(...)` does not send the header on it.
- Synchronized the vendored public OpenAPI fixture with canonical 0.9.22
  (canonical snapshot SHA-256 `3c3a1f2c93ff9c1ac8c3fd2fec95cdf1da0bf1ed0627dbb9bba347ac02886266`;
  vendored fixture SHA-256 `2475aaa684b36d134e0a7fec817b881ef3a1d55ff48561fa0ebdf1d6db12624b`),
  covering 205 paths and 364 operations.

## [0.9.21] - 2026-12-25

This source snapshot includes the canonical 0.9.21 API changes.

### Added

- `client.voiceV2RecordingConfigurations()` with `create`, `fetch` (by id or unique name),
  `list` (`pageSize`/`pageToken`, `content`/`meta` page), `update` (full replace) and
  `delete` for `/v2/Configurations/Recording` and `/v2/Configurations/Recording/{IdOrUniqueName}`
  (`voice.v2.recordingConfigurations.*`) on the default host with JSON request bodies.

### Changed

- Synchronized the vendored public OpenAPI fixture with canonical 0.9.21
  (canonical snapshot SHA-256 `08a01232fad6d3ee6d64f2e942b57b9b8e1de25ea8f6cac6e9dbee6640c07018`;
  vendored fixture SHA-256 `dc90b51a09f7e524ef03901327b356a29221bc6bad7427c14e0e2e88228a5c69`),
  covering 204 paths and 361 operations.

## [0.9.20] - 2026-12-24

This source snapshot includes the canonical 0.9.20 API changes.

### Added

- `client.sip().credentialLists().deleteProvisionCode(...)` revokes an unused or previously
  redeemed provisioning grant with a bodyless `DELETE` and a 204 success response. Unknown,
  foreign, mismatched and already-revoked grants use the canonical 404 response; revocation does
  not rotate the SIP password or disconnect a phone that already redeemed the code.

### Changed

- Synchronized the vendored public OpenAPI fixture with canonical 0.9.20
  (canonical snapshot SHA-256 `7f67ea08224056f2c0c42935ed27a88c308690185a56cbe253c75d6408599dda`;
  vendored fixture SHA-256 `d1db8af1c775f0d4820dc42275024baf17533f60e616cb04aa92a5752fbf0260`),
  covering 202 paths and 356 operations.

## [0.9.19] - 2026-12-23

This release includes the canonical 0.9.19 API changes.

### Changed

- Service-scoped Bindings list now accepts repeatable `BindingType` and `Identity`
  query parameters, encoded as repeated form fields.
- Conversations error and 202 responses are documented more precisely.
- Synchronized the vendored public OpenAPI fixture with canonical 0.9.19
  (canonical snapshot SHA-256 `a6522c9861e87cfa445d066b4669bf15bcba15aa58a0580cdf0ec21740771406`;
  vendored fixture SHA-256 `c205ab88f6a5c0c87e91be1a92cfa1873145963c22f244277c674f076030ea00`),
  covering 201 paths and 355 operations.

## [0.9.18] - 2026-12-23

This release includes the canonical 0.9.18 API changes.

### Changed

- Messaging Service `inbound_request_url`, `fallback_url`, and `status_callback`
  are nullable until a request names them.
- Messaging Service responses now include `links` and
  `us_app_to_person_registered`.
- Synchronized the vendored public OpenAPI fixture with canonical 0.9.18
  (canonical snapshot SHA-256 `fc6d20a8236c8d7811d8d9248cab55c6265654582e135c7bdc02adbe6cd5a47c`;
  vendored fixture SHA-256 `ef341c7028efe37568ae24e171aec9a6c1df06e9ef29768dad10357c26084eb1`),
  covering 201 paths and 355 operations.

## [0.9.17] - 2026-12-22

Built against canonical OpenAPI 0.9.17 (201 paths, 355 operations).

### Changed

- Archive deletion (`DELETE /v1/Archives/{Date}/Calls/{Sid}`) is documented as
  asynchronous: a 204 acknowledges the deletion and the archive files are
  rewritten asynchronously. The operation also documents a 503 response when
  archive deletion is not configured on the deployment.
- `GET /v1/Exports/Calls/Days` documents a 404 response when the deployment has
  no exported-day store.

## [0.9.16] - 2026-12-22

Rebuilt against canonical OpenAPI 0.9.16 (201 paths, 355 operations; canonical snapshot SHA-256
`7c12f4e936b6905174dfcddd998a8d61d9882e025eb0220715269d88f8e8eff1`; vendored fixture SHA-256
`83f186d65a77fd566070c725fceb89ac23855bd47ebb48d4918a760928cefd2e` after the established public
base-URL substitution). This release includes the SDK-visible changes introduced in OpenAPI 0.9.14,
0.9.15 and 0.9.16.

### Added

- Account- and service-scoped Message ChannelMetadata are available through
  `conversations().messages(...).channelMetadata(...).fetch()` and the equivalent service scope.
  Both methods decode `ConversationsV1ConversationMessageChannelMetadata` on the Conversations host.
- `services().scope(...).users().conversations(...)` now provides `fetch`, `update` and `delete` for
  `/v1/Services/{ChatServiceSid}/Users/{UserSid}/Conversations/{ConversationSid}`. Updates use
  `UpdateConversationsV1ServiceUserConversationRequest`, with optional `lastReadMessageIndex`,
  `lastReadTimestamp` and `notificationLevel` builder fields, and return the existing
  `ConversationsV1ServiceUserConversation` model.
- Account- and service-scoped Conversation webhook create and update builders support repeated
  `Configuration.Filters` and `Configuration.Triggers` plus `Configuration.ReplayAfter`. Their
  dotted form names and value types match the API contract; updates accept `ReplayAfter` too.

### Breaking changes

- `ConversationsV1ConfigAddressList` now decodes the required `address_configurations` response
  property. Use `getAddressConfigurations()` / `setAddressConfigurations(...)` instead of the former
  `Addresses` accessors.

### Changed

- Both Conversation Message Receipt models preserve a JSON `null` status through their nullable
  `String` status fields and getters.
- The SIP provisioning-code schema uses the valid `AB23-CDEF` example and documents its
  nine-character minimum/maximum length and allowed-character pattern.
- Contract expectations now cover all 355 operations across 201 paths. Exactly 55 operations
  continue to declare `Idempotency-Key` support.

## [0.9.13] - 2026-12-22

Rebuilt against canonical OpenAPI 0.9.13 (198 paths, 350 operations; canonical snapshot SHA-256
`ea1344b9994190cd4c3047341c7a217283b16978b6412d8f56030abd24395612`; vendored fixture SHA-256
`79b6c6271105f9f098c0a331694043863eadebcf0de548618be04c15b71aba82` after the established public
base-URL substitution).

### Added

- `client.sip().credentialLists().createProvisionCode(...)` for
  `POST /SIP/CredentialLists/{CredentialListSid}/Credentials/{Sid}/ProvisionCodes.json`. This VoiceML
  extension mints a single-use 30-day device activation code and decodes the 201 response into
  `SipProvisionCode`. `CreateSipProvisionCodeRequest.domain(...)` accepts a bare label or a full
  `<label>.vml.voice.tel` name, and `client.withIdempotencyKey(...)` supplies the optional
  `Idempotency-Key` header.

## [0.9.12] - 2026-12-21

Rebuilt against final canonical OpenAPI 0.9.12 (349 operations).

### Added

- `client.voiceV1().archivedCalls()` with `delete(String, String)` and a `LocalDate` overload:
  `DELETE /v1/Archives/{Date}/Calls/{Sid}`. Deletion affects only the archived Bulk Export record;
  unknown calls and repeated deletion are idempotent 204 responses, and the live Voice API call is
  not deleted.
- `client.voiceV1().exportDays()` with `list()` and `fetch(String)` / `fetch(LocalDate)`:
  list exported Calls Day metadata and fetch gzip JSON-lines Day files through their presigned
  redirects.

## [0.9.11] - 2026-12-21

Rebuilt against canonical OpenAPI 0.9.11 (346 operations), including the 0.9.10 Message Feedback
contract update.

### Added

- Call update (`UpdateCallRequest`): `TimeLimit` — re-arms the call's maximum duration from answer;
  `-1` removes the cap.
- Conference participants create (`CreateParticipantRequest`): `Byoc` — BYOC trunk SID used when
  `To` is a telephone number.

### Changed

- Message Feedback create (`CreateMessageFeedbackRequest`): `Outcome` is now required. The
  no-argument `messages().createFeedback(String)` overload was removed; callers must pass a body
  with `outcome("confirmed")` or `outcome("unconfirmed")`. A missing outcome is rejected locally
  with `ValidationException`. The server now answers 200 (was 201) and returns 400 for missing or
  invalid outcomes or an unknown message.

## [0.9.9] - 2026-12-20

Rebuilt against canonical OpenAPI 0.9.9 (346 operations). The only SDK-visible change from 0.9.8
is a new request field on the recording-create endpoint.

### Added

- Recording-create (`StartRecordingRequest`): `Trim` — `trim-silence` trims leading and trailing
  silence from the finished recording; the REST default is `do-not-trim`, unlike the `<Record>` verb.

### Dependencies

- maven-surefire-plugin 3.6.1 → 3.7.0.

## [0.9.8] - 2026-12-20

Rebuilt against canonical OpenAPI 0.9.8 (346 operations). 0.9.6 and 0.9.7 were never released, so
their changes ship here too.

### Added

- `ConferencesResource.update(String, UpdateConferenceRequest)`: `Status` is optional, and
  `AnnounceUrl` / `AnnounceMethod` play an announcement to the whole conference. `end(...)` is
  unchanged.
- Conference participants update (`UpdateParticipantRequest`): `AnnounceUrl`, `AnnounceMethod`,
  `HoldUrl`, `HoldMethod`, `BeepOnExit`, `EndConferenceOnExit`.
- Conference participants create (`CreateParticipantRequest`): `Beep`, `WaitUrl`, `WaitMethod`,
  `MaxParticipants`; participant recording (`Record`, `RecordingChannels`, `RecordingTrack`,
  `RecordingStatusCallback`, `RecordingStatusCallbackMethod`, `Trim`); conference recording
  (`ConferenceRecord`, `ConferenceTrim`, `ConferenceRecordingStatusCallback`,
  `ConferenceRecordingStatusCallbackMethod`, `ConferenceRecordingStatusCallbackEvent` as repeated
  keys); answering-machine detection (`MachineDetection`, `MachineDetectionTimeout`,
  `MachineDetectionSpeechThreshold`, `MachineDetectionSpeechEndThreshold`,
  `MachineDetectionSilenceTimeout`, `AmdStatusCallback`, `AmdStatusCallbackMethod`).
- IncomingPhoneNumbers create, typed create and update: `VoiceCallerIdLookup`.
  `CreateTypedIncomingPhoneNumberRequest` (Local / Mobile / TollFree) now carries the voice
  fallback, SMS, Application and status-callback fields.
- `RecordingsResource.getAudio(String, Integer)`: `RequestedChannels` (`2` dual-channel, `1` mono
  downmix).
- VoiceML extensions: `RetentionBackupEnabled` on `UpdateAccountRequest`; `AdvancedOptOut` on
  Messaging Service create and update.
- `page` / `pageToken` on `ListMonitorAlertsParams`, `ListConversationsV1ParticipantConversationsParams`,
  `ListConversationsV1ServiceParticipantConversationsParams` and
  `ListConversationsV1ServiceBindingsParams`; the Voice v1, Conversations and Monitor lists now send
  `Page` / `PageToken` from `ListPageParams`, and the Pricing countries lists gain
  `list(ListPageParams)`.
- `Application.getPublicApplicationConnectEnabled()`.
- `NotificationFetch` (extends `Notification`): `request_variables`, `response_body` and
  `response_headers`, returned by `NotificationsResource.get` and `CallsResource.getNotification`.
- `VoicemlClient.withIdempotencyKey(String)`: sends the optional `Idempotency-Key` header on the 54
  `POST` operations that declare it. An empty key raises `ValidationException`.
- Canonical 0.9.6 surface: API Keys, user-defined messages and subscriptions, Voice dialing
  permissions, SIP Domain recording settings.

### Changed

- The Voice v1, Conversations and Monitor lists no longer reject `Page` / `PageToken`; only the
  Assistants lists still accept `PageSize` alone.
- `GET /v1/Alerts` is paged by `Page`: `iterate(...)` follows `meta.next_page_url`.
- Queue `MaxSize` documentation: 1-5000, default 1000.
- `UsageRecord.category` and `ListUsageRecordsParams.category` are open strings.
- A JSON `null` now stays `null`: `PricingPhoneNumberCountry.getPhoneNumberPrices()` (an
  `IsoCountry` with no data answers 200 with every field `null`) and
  `VoiceV1DialingPermissionsCountry.getCountryCodes()` no longer turn it into an empty list.

### Tests

- The contract suite checks that every response field the spec declares nullable (814 fields)
  decodes JSON `null` to `null`, and audits the models of the generic Pricing countries fetches.

## [0.9.5] - 2026-10-21

### Added

- Calls create (`CreateCallRequest`): `TimeLimit` — max call duration in seconds. An explicit `0`
  or a value above `14400` is rejected server-side; a negative value disables the limit.
- Conference participants create (`CreateParticipantRequest`): `ConferenceStatusCallback`,
  `ConferenceStatusCallbackMethod`, `ConferenceStatusCallbackEvent`.
- Conference recordings update (`UpdateRecordingRequest`): `PauseBehavior`, via the new
  `UpdateRecordingRequest(String status, String pauseBehavior)` constructor.
- Applications create + update (`ApplicationBody`): `SmsUrl`, `SmsMethod`, `SmsFallbackUrl`,
  `SmsFallbackMethod`, `PublicApplicationConnectEnabled`.
- Messages create (`CreateMessageRequest`): `SendAt` (`sendAt(String)` / `sendAt(Instant)`) and
  `ScheduleType` (`fixed` is the only supported value) for scheduled sends.
- Call transcriptions start (`StartTranscriptionRequest`): `SpeechModel`,
  `EnableAutomaticPunctuation`, `IntelligenceService`.

### Changed

- Call transcriptions start: `StatusCallback` is renamed to `StatusCallbackUrl`
  (`StartTranscriptionRequest.Builder.statusCallback` → `statusCallbackUrl`). The old wire name was
  never applied server-side, so no behaviour changes.

## [0.9.4] - 2026-10-21

### Added

- IncomingPhoneNumbers create/update: `VoiceApplicationSid`, `StatusCallback`,
  `StatusCallbackMethod`; OutgoingCallerIds create: `CallDelay`, `Extension`, `StatusCallback`,
  `StatusCallbackMethod`.

### Build

- `central-publishing-maven-plugin` 0.11.0 → 0.12.0. With Maven 3.10.0, the default on GitHub's
  `ubuntu-latest` runners, 0.11.0 left `maven-metadata-local.xml` and `_remote.repositories` in
  the upload bundle, and the Central Portal rejected the v0.9.3 deployment ("Bundle has content
  that does NOT have a .pom file"). The publish workflow no longer pins an older Maven, and a new
  CI job builds the bundle on every push and fails if its layout would be rejected.

## [0.9.3] - 2026-10-18

### Breaking changes

Removed endpoints. The server answers these with 405 Method Not Allowed (code 20004); the paths
now accept only `POST`, so `startStream` / `stopStream`, `startSiprec` / `stopSiprec` and
`startTranscription` / `stopTranscription` stay:

- `CallsResource.listStreams`, `iterateStreams`: `GET /2010-04-01/Accounts/{AccountSid}/Calls/{CallSid}/Streams.json`
- `CallsResource.getStream`: `GET /2010-04-01/Accounts/{AccountSid}/Calls/{CallSid}/Streams/{Sid}.json`
- `CallsResource.listSiprec`, `iterateSiprec`: `GET /2010-04-01/Accounts/{AccountSid}/Calls/{CallSid}/Siprec.json`
- `CallsResource.getSiprec`: `GET /2010-04-01/Accounts/{AccountSid}/Calls/{CallSid}/Siprec/{Sid}.json`
- `CallsResource.listTranscriptions`, `iterateTranscriptions`: `GET /2010-04-01/Accounts/{AccountSid}/Calls/{CallSid}/Transcriptions.json`
- `CallsResource.getTranscription`: `GET /2010-04-01/Accounts/{AccountSid}/Calls/{CallSid}/Transcriptions/{Sid}.json`
- The `StreamList` and `SiprecList` models are removed. `TranscriptionList` now models the
  post-recording transcription lists (`GET …/Transcriptions.json`,
  `GET …/Recordings/{RecordingSid}/Transcriptions.json`); its items are `Transcription`.

Pagination:

- Every `iterate…(...)` method returns a lazy `Pager<T>` (an `Iterable<T>` with `stream()`)
  instead of an eagerly collected `List<T>`. Collect explicitly if you need a list:
  `client.calls().iterate().stream().collect(Collectors.toList())`.
- `Page.getTotal()` / `setTotal()` and `getNumPages()` / `setNumPages()` are removed from every
  list envelope; the API no longer returns `total` or `num_pages`. `NotificationsList` and
  `EventsList` now extend `Page` (gaining `start`, `end`, `first_page_uri`, `next_page_uri`,
  `previous_page_uri`) and lose their own `getTotal()`.
- The `/v1` lists that declare only `PageSize` (Conversations, Voice v1, Assistants tools /
  knowledge / policies / sessions / messages / feedback) no longer send `Page` / `PageToken`; setting
  either on the `ListPageParams` passed to them raises `ValidationException`. Use
  `VoicemlClient.nextPage(...)` to follow `meta.next_page_url`.

Requests:

- `GET …/Calls.json`: `ListCallsParams.Builder.startTimeGte` / `startTimeLte` are removed. They
  sent `StartTime>=` / `StartTime<=`, which the API does not declare. Use `startTimeGt` /
  `startTimeLt` (`StartTime>` / `StartTime<`).
- `POST …/Messages.json`: `CreateMessageRequest.Builder.build()` raises `ValidationException`
  when neither `Body` nor `MediaUrl` is set, and `messages().create(null)` raises
  `ValidationException` instead of sending an empty form.
- `POST …/IncomingPhoneNumbers/Local.json`, `…/Mobile.json`, `…/TollFree.json`: `createLocal`,
  `createMobile` and `createTollFree` take the new `CreateTypedIncomingPhoneNumberRequest`
  (`PhoneNumber`, `VoiceUrl`, `VoiceMethod`) and no longer send `VoiceFallbackUrl` /
  `VoiceFallbackMethod`, which those endpoints do not accept.
- `POST …/Calls/{CallSid}/UserDefinedMessages.json`: `sendUserDefinedMessage(callSid, payload)` is
  replaced by `sendUserDefinedMessage(callSid)`; the endpoint declares no body (the server
  answers 501).
- `GET …/Calls/{CallSid}/Notifications/{Sid}.json` and `GET …/Notifications/{Sid}.json`:
  `calls().getNotification(...)` and `notifications().get(...)` return the typed `Notification`
  instead of `Map<String, Object>`. `NotificationsList.getNotifications()` returns
  `List<Notification>` and `EventsList.getEvents()` returns `List<CallEvent>` (were `List<Object>`).
- Path parameters are percent-encoded per RFC 3986 (`+` → `%2B`, space → `%20`, `/` → `%2F`,
  `?` → `%3F`, `#` → `%23`, `%` → `%25`). A `null`, empty, `.` or `..` identifier raises
  `ValidationException` before anything is sent; previously an empty SID was dropped from the
  path (`calls().get("")` requested `GET …/Calls.json`), and Pricing numbers were form-encoded
  (a space became `+`).
- `Transport.request(...)` / `requestJson(...)` send the path exactly as given and no longer append
  `.json`; the resource classes build the suffix from the route (`…/Recordings/Twilio.CURRENT`
  now correctly requests `Twilio.CURRENT.json`).

Responses and errors:

- Response fields the API no longer returns are removed: `Application.statusCallbackEvent`,
  `Participant.apiVersion`, `QueueMember.accountSid`, `Stream.apiVersion` / `dateCreated`,
  `SiprecSession.apiVersion` / `dateCreated` / `connectorName`, and
  `CallTranscription.apiVersion` / `dateCreated` / `languageCode` / `transcriptionEngine`.
- Every model enum has an `UNKNOWN` constant (`AnsweredBy.UNKNOWN` already existed). A value this
  SDK version does not recognise decodes to `UNKNOWN` (it used to become `null`), and `fromString`
  returns `UNKNOWN` for unrecognised text. Sending `UNKNOWN` raises `ValidationException`.
- `ApiException.setMoreInfo(String)` is removed: exceptions are immutable, and `more_info` is set
  through the new constructors.
- `Transport.mapper()` is removed: the SDK's `ObjectMapper` is private. Use `Transport.decode(...)`.
- Setting both `apiKey(...)` and `authToken(...)` raises `ConfigurationException` (was
  `IllegalStateException`), as do an invalid `baseUrl` (not absolute `http(s)`, or carrying user
  info, a query or a fragment) and a zero or negative `timeout`.

### Fixed

- `POST` / `PATCH` requests (`calls.create`, `messages.create`, every create and update) are no
  longer retried on 500 / 502 / 503 / 504, read timeouts or reset connections, so a call or message
  is never sent twice by the SDK. They are retried only on 429 and on connection failures where the
  request provably was not sent (DNS failure, connection refused, connect timeout, TLS handshake
  failure). `GET` / `HEAD` / `PUT` / `DELETE` keep retrying on 429 / 5xx and network errors.
- `Retry-After` is parsed as delta-seconds or an HTTP-date (it was seconds only, and accepted
  `Infinity`). A delay above 60 seconds is not slept: the error is raised immediately with the
  requested delay on `ApiException.getRetryAfter()`. Backoff uses full jitter (0.5 s base, 8 s
  maximum). Interrupting a waiting thread aborts the request instead of continuing to retry.
- Auto-pagination follows `next_page_uri` verbatim, including its `PageToken`, resolved against the
  host that served the page. It no longer rebuilds `Page=N+1`, which looped forever on Calls and
  Conferences and failed with 400 on page 2 of Messages and Recordings. It stops on an empty link
  or an empty page, and raises `PaginationException` for a link that does not advance or points at
  another host.
- `VoicemlClient.Builder.options(ClientOptions)` now carries the Messaging Service and
  Conversations host overrides; previously `messagingV1()` and `conversationsV1()` were routed to the
  base host.
- Recording audio (`recordings().getAudio`) uses the client's `HttpClient` and timeout instead of
  a fresh client per call, follows redirects manually (at most 5), drops `Authorization` once a
  redirect leaves the API origin, refuses an https→http redirect and sends
  `Accept: audio/*, */*`.
- Diagnostics (`health`, `openapiJson`) go through the client's transport (its `HttpClient`, proxy,
  timeout, retries and `User-Agent`) instead of a hard-coded 10-second client, still without
  `Authorization`. A 503 from `/health` raises `ServerException` without retrying; `warnings` and
  `failures` default to empty lists when the server omits them.
- Timeouts raise `RequestTimeoutException` and other network failures `TransportException` (both
  `ApiException` subclasses with status 0, cause preserved). A 2xx body that is not valid JSON
  raises `ApiException` "could not decode HTTP 200 response…" with the parser error as cause.
- Unknown response properties are ignored globally, not only on annotated classes.
- `GetRecordingParams` Javadoc had an unterminated inline tag.

### Added

- The 22 operations that were never implemented:
  - `client.accounts()`: `fetch()` / `fetch(sid)` and `update(...)` for `GET` / `POST /2010-04-01/Accounts/{Sid}.json`.
  - `client.balance().fetch()`: `GET …/Balance.json`.
  - `client.outgoingCallerIds()`: list, iterate, create (returns a `ValidationRequest`), fetch, update and delete (`…/OutgoingCallerIds.json`, `…/OutgoingCallerIds/{Sid}.json`).
  - `client.messages()`: `listMedia`, `iterateMedia`, `fetchMedia` and `deleteMedia` (`…/Messages/{MessageSid}/Media[/{Sid}].json`).
  - `client.exports()`: `list()` and `download(date)` (`…/Exports.json`, `…/Exports/{Date}`).
  - `client.transcriptions()`: list, iterate, fetch and delete (`…/Transcriptions[/{Sid}].json`).
  - `client.recordings()`: `listTranscriptions`, `iterateTranscriptions`, `getTranscription` and `deleteTranscription` (`…/Recordings/{RecordingSid}/Transcriptions[/{Sid}].json`).
  - `client.conferences().startRecording(...)`: `POST …/Conferences/{ConferenceSid}/Recordings.json`.
  - `client.diagnostics().openapiYaml()` and `openapiYml()`.
- The 14 operations added to the API since 0.9.2:
  - `client.usageRecords()`: `list` plus `listAllTime`, `listDaily`, `listLastMonth`, `listMonthly`, `listThisMonth`, `listToday`, `listYearly` and `listYesterday` (`…/Usage/Records[/{Window}].json`).
  - `client.sip().registrations()`: list and iterate (`…/SIP/Registrations.json`).
  - `client.messagingV1().services().phoneNumbers(serviceSid)`: list, create, fetch and delete (`/v1/Services/{Sid}/PhoneNumbers[/{Sid}]`, on the messaging host).
- The 4 operations newly documented in the API:
  - `client.monitorV1().alerts()`: list (`GET /v1/Alerts`, filters `LogLevel` / `StartDate` / `EndDate`, a single `PageSize`-limited page in the `meta` envelope), fetch (`GET /v1/Alerts/{Sid}`, with the stored request/response detail) and `iterate` over the page.
  - `client.messages().createFeedback(...)`: `POST …/Messages/{Sid}/Feedback.json` with `Outcome=confirmed|unconfirmed`; the no-argument-body overload submits an empty body.
  - `client.accounts().rotateKey()`: `POST …/Accounts/{AccountSid}/RotateKey.json`, returning `AccountWithKey` with the freshly generated `api_key`. A concurrent update raises `ConflictException` (code 20409).
- Request parameters the API accepts:
  - `messages.create`: `MediaUrl` (repeated keys, for MMS), `ValidityPeriod` and `StatusCallbackMethod`.
  - IncomingPhoneNumbers create and update: `SmsUrl`, `SmsMethod`, `SmsFallbackUrl`, `SmsFallbackMethod` and `SmsApplicationSid`.
  - IncomingPhoneNumbers list: `FriendlyName`, `Beta` and `Origin`.
  - Applications create and update: `MessageStatusCallback` and `SmsStatusCallback`.
  - Call recordings: `RecordingTrack` on start; `PauseBehavior` on update, via the new `UpdateCallRecordingRequest`.
  - SIP Domains, CredentialLists, IpAccessControlLists and IpAddresses lists: `FriendlyName`, via the new `ListSipParams`.
- Response fields:
  - `Application`: `sms_url`, `sms_method`, `sms_fallback_url`, `sms_fallback_method`, `message_status_callback` and `sms_status_callback`.
  - `IncomingPhoneNumber`: `subresource_uris`.
  - `MessagingService`: `advanced_opt_out`.
  - `Recording`: `track`.
  - New typed models: `Notification`, `CallEvent`, `Account`, `Balance`, `OutgoingCallerId`, `ValidationRequest`, `MessageMedia`, `Transcription`, `UsageRecord`, `SipRegistration`, `MessagingServicePhoneNumber` and `Export`.
  - New typed models for the newly documented operations: `MonitorV1Alert` / `MonitorV1AlertList`, `MessageFeedback` (+ `CreateMessageFeedbackRequest`), `AccountWithKey`, and `ListMonitorAlertsParams`.
- `RequestValidator` validates and computes the `X-Twilio-Signature` webhook signature (HMAC-SHA1 over the URL plus sorted parameters). It compares in constant time and accepts the default port added or removed.
- Pagination helpers:
  - `VoicemlClient.nextPage(page, Type.class)` for both `/2010-04-01` and `/v1` lists.
  - `VoicemlClient.paginate(firstPage, Type.class, items)`.
  - `Page.hasNextPage()`.
  - The `MetaPage` interface on `/v1` list envelopes.
  - `iterateEvents` on calls; `iterate` on notifications.
- `VoicemlClient.builder().buildDiagnostics()` reaches the unauthenticated diagnostics without credentials.
- New exceptions: `TransportException`, `RequestTimeoutException`, `MethodNotAllowedException` (405), `ValidationException` and `PaginationException`. `ApiException.getRetryAfter()` is new.
- Form and query values: `java.time` dates and date-times are sent as ISO-8601 UTC, `LocalDate` as `YYYY-MM-DD`, and maps / JSON trees as compact JSON. `ListUsageRecordsParams` accepts `LocalDate`.
- The jar manifest declares `Automatic-Module-Name: com.voicetel.voiceml`.

### Security

- jackson-databind / jackson-core 2.22.1 → **2.22.3**, which fixes:
  - jackson-databind: GHSA-cxp5-3px4-pw24, GHSA-wv8q-qhhj-9h54, GHSA-q4xh-88c3-wmh7, GHSA-gx83-3vf8-gh7j and GHSA-wjgm-6hv5-3cvf;
  - jackson-core: GHSA-7hhh-6rmp-j9qf and GHSA-p6pp-m3f8-5c89.

  0.9.2 on Maven Central pins 2.22.0. The modules are aligned through `jackson-bom`, and `jackson-core` / `jackson-annotations` are now declared explicitly.
- Retry behaviour no longer replays non-idempotent requests (see Fixed).
- Credentials are never forwarded across a redirect to another origin, and pagination links to other hosts are refused.
- `ClientOptions` and `RequestValidator` have redacted `toString()` output.
- The `AccountWithKey` returned by `accounts().rotateKey(...)` renders its secret `api_key` as `[redacted]` in `toString()`; no other debug output includes the rotated key.

### Docs

- README:
  - Coverage is stated as 333 of 333 operations.
  - Authentication is described correctly: your VoiceML AccountSid and API key in the HTTP Basic positions twilio-java uses; Twilio-issued credentials do not work.
  - Retry, `Retry-After` and pagination behaviour is documented, `getTotal()` is gone, and the `StartTime<` / `StartTime>` names are correct.
  - The full resource table, webhook validation, downloads and credential-less diagnostics are covered.
  - Every Java example compiles; this is checked by `ReadmeSnippetsTest`.
- SECURITY.md lists 0.9.x as supported and describes the retry, redirect, pagination-host and path-encoding behaviour.
- Placeholder phone numbers use the fictional `+1 415 555 01xx` range.
- The POM declares the licence as "MIT with Commons Clause" and points the project URL at the GitHub repository.
- CI:
  - A lint job runs `-Xlint:all` with warnings as errors, plus javadoc doclint `all,-missing`.
  - Tests run on JDK 17 and 21.
  - A JUnit-free runtime smoke test runs on JDK 11.
  - Publishing requires the test job and a tag that matches the POM and `Version.java`.
