package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;

/**
 * The Twilio-compatible Voice v1 API ({@code /v1/*} on the default host). Sub-resources:
 *
 * <ul>
 *   <li>{@link #ipRecords()} — {@code /v1/IpRecords}.
 *   <li>{@link #sourceIpMappings()} — {@code /v1/SourceIpMappings}.
 *   <li>{@link #byocTrunks()} — {@code /v1/ByocTrunks}.
 *   <li>{@link #connectionPolicies()} — {@code /v1/ConnectionPolicies} + nested Targets.
 *   <li>{@link #settings()} — {@code /v1/Settings} (DialingPermissions).
 *   <li>{@link #archivedCalls()} — {@code /v1/Archives/{Date}/Calls/{Sid}}.
 *   <li>{@link #exportDays()} — {@code /v1/Exports/Calls/Days[/{Day}]}.
 * </ul>
 */
public final class VoiceV1Resource {

    private final VoiceV1IpRecordsResource ipRecords;
    private final VoiceV1SourceIpMappingsResource sourceIpMappings;
    private final VoiceV1ByocTrunksResource byocTrunks;
    private final VoiceV1ConnectionPoliciesResource connectionPolicies;
    private final VoiceV1SettingsResource settings;
    private final VoiceV1DialingPermissionsResource dialingPermissions;
    private final VoiceV1ArchivedCallsResource archivedCalls;
    private final VoiceV1ExportDaysResource exportDays;

    public VoiceV1Resource(Transport transport) {
        this.ipRecords = new VoiceV1IpRecordsResource(transport);
        this.sourceIpMappings = new VoiceV1SourceIpMappingsResource(transport);
        this.byocTrunks = new VoiceV1ByocTrunksResource(transport);
        this.connectionPolicies = new VoiceV1ConnectionPoliciesResource(transport);
        this.settings = new VoiceV1SettingsResource(transport);
        this.dialingPermissions = new VoiceV1DialingPermissionsResource(transport);
        this.archivedCalls = new VoiceV1ArchivedCallsResource(transport);
        this.exportDays = new VoiceV1ExportDaysResource(transport);
    }

    public VoiceV1IpRecordsResource ipRecords() { return ipRecords; }
    public VoiceV1SourceIpMappingsResource sourceIpMappings() { return sourceIpMappings; }
    public VoiceV1ByocTrunksResource byocTrunks() { return byocTrunks; }
    public VoiceV1ConnectionPoliciesResource connectionPolicies() { return connectionPolicies; }
    public VoiceV1SettingsResource settings() { return settings; }
    public VoiceV1DialingPermissionsResource dialingPermissions() { return dialingPermissions; }
    public VoiceV1ArchivedCallsResource archivedCalls() { return archivedCalls; }
    public VoiceV1ExportDaysResource exportDays() { return exportDays; }
}
