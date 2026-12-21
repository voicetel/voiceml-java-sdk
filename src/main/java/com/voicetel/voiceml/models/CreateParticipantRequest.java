package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Form body for {@code POST /Conferences/{sid}/Participants}. {@code from} and {@code to} are required. */
public final class CreateParticipantRequest {

    private final String from;
    private final String to;
    private final String byoc;
    private final String label;
    private final Boolean muted;
    private final Boolean startConferenceOnEnter;
    private final Boolean endConferenceOnExit;
    private final Integer timeout;
    private final String statusCallback;
    private final String statusCallbackMethod;
    private final String statusCallbackEvent;
    private final String conferenceStatusCallback;
    private final String conferenceStatusCallbackMethod;
    private final String conferenceStatusCallbackEvent;
    private final String callSidToCoach;
    private final String clientNotificationUrl;
    private final Boolean coaching;
    private final Integer timeLimit;
    private final String beep;
    private final String waitUrl;
    private final String waitMethod;
    private final Integer maxParticipants;
    private final Boolean record;
    private final String recordingChannels;
    private final String recordingStatusCallback;
    private final String recordingStatusCallbackMethod;
    private final String recordingTrack;
    private final String trim;
    private final String conferenceRecord;
    private final String conferenceTrim;
    private final String conferenceRecordingStatusCallback;
    private final String conferenceRecordingStatusCallbackMethod;
    private final List<String> conferenceRecordingStatusCallbackEvent;
    private final String machineDetection;
    private final Integer machineDetectionTimeout;
    private final Integer machineDetectionSpeechThreshold;
    private final Integer machineDetectionSpeechEndThreshold;
    private final Integer machineDetectionSilenceTimeout;
    private final String amdStatusCallback;
    private final String amdStatusCallbackMethod;

    private CreateParticipantRequest(Builder b) {
        this.from = b.from;
        this.to = b.to;
        this.byoc = b.byoc;
        this.label = b.label;
        this.muted = b.muted;
        this.startConferenceOnEnter = b.startConferenceOnEnter;
        this.endConferenceOnExit = b.endConferenceOnExit;
        this.timeout = b.timeout;
        this.statusCallback = b.statusCallback;
        this.statusCallbackMethod = b.statusCallbackMethod;
        this.statusCallbackEvent = b.statusCallbackEvent;
        this.conferenceStatusCallback = b.conferenceStatusCallback;
        this.conferenceStatusCallbackMethod = b.conferenceStatusCallbackMethod;
        this.conferenceStatusCallbackEvent = b.conferenceStatusCallbackEvent;
        this.callSidToCoach = b.callSidToCoach;
        this.clientNotificationUrl = b.clientNotificationUrl;
        this.coaching = b.coaching;
        this.timeLimit = b.timeLimit;
        this.beep = b.beep;
        this.waitUrl = b.waitUrl;
        this.waitMethod = b.waitMethod;
        this.maxParticipants = b.maxParticipants;
        this.record = b.record;
        this.recordingChannels = b.recordingChannels;
        this.recordingStatusCallback = b.recordingStatusCallback;
        this.recordingStatusCallbackMethod = b.recordingStatusCallbackMethod;
        this.recordingTrack = b.recordingTrack;
        this.trim = b.trim;
        this.conferenceRecord = b.conferenceRecord;
        this.conferenceTrim = b.conferenceTrim;
        this.conferenceRecordingStatusCallback = b.conferenceRecordingStatusCallback;
        this.conferenceRecordingStatusCallbackMethod = b.conferenceRecordingStatusCallbackMethod;
        this.conferenceRecordingStatusCallbackEvent = b.conferenceRecordingStatusCallbackEvent;
        this.machineDetection = b.machineDetection;
        this.machineDetectionTimeout = b.machineDetectionTimeout;
        this.machineDetectionSpeechThreshold = b.machineDetectionSpeechThreshold;
        this.machineDetectionSpeechEndThreshold = b.machineDetectionSpeechEndThreshold;
        this.machineDetectionSilenceTimeout = b.machineDetectionSilenceTimeout;
        this.amdStatusCallback = b.amdStatusCallback;
        this.amdStatusCallbackMethod = b.amdStatusCallbackMethod;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        form.put("From", from);
        form.put("To", to);
        if (byoc != null) form.put("Byoc", byoc);
        if (label != null) form.put("Label", label);
        if (muted != null) form.put("Muted", muted);
        if (startConferenceOnEnter != null) form.put("StartConferenceOnEnter", startConferenceOnEnter);
        if (endConferenceOnExit != null) form.put("EndConferenceOnExit", endConferenceOnExit);
        if (timeout != null) form.put("Timeout", timeout);
        if (statusCallback != null) form.put("StatusCallback", statusCallback);
        if (statusCallbackMethod != null) form.put("StatusCallbackMethod", statusCallbackMethod);
        if (statusCallbackEvent != null) form.put("StatusCallbackEvent", statusCallbackEvent);
        if (conferenceStatusCallback != null) form.put("ConferenceStatusCallback", conferenceStatusCallback);
        if (conferenceStatusCallbackMethod != null) form.put("ConferenceStatusCallbackMethod", conferenceStatusCallbackMethod);
        if (conferenceStatusCallbackEvent != null) form.put("ConferenceStatusCallbackEvent", conferenceStatusCallbackEvent);
        if (callSidToCoach != null) form.put("CallSidToCoach", callSidToCoach);
        if (clientNotificationUrl != null) form.put("ClientNotificationUrl", clientNotificationUrl);
        if (coaching != null) form.put("Coaching", coaching);
        if (timeLimit != null) form.put("TimeLimit", timeLimit);
        if (beep != null) form.put("Beep", beep);
        if (waitUrl != null) form.put("WaitUrl", waitUrl);
        if (waitMethod != null) form.put("WaitMethod", waitMethod);
        if (maxParticipants != null) form.put("MaxParticipants", maxParticipants);
        if (record != null) form.put("Record", record);
        if (recordingChannels != null) form.put("RecordingChannels", recordingChannels);
        if (recordingStatusCallback != null) form.put("RecordingStatusCallback", recordingStatusCallback);
        if (recordingStatusCallbackMethod != null) form.put("RecordingStatusCallbackMethod", recordingStatusCallbackMethod);
        if (recordingTrack != null) form.put("RecordingTrack", recordingTrack);
        if (trim != null) form.put("Trim", trim);
        if (conferenceRecord != null) form.put("ConferenceRecord", conferenceRecord);
        if (conferenceTrim != null) form.put("ConferenceTrim", conferenceTrim);
        if (conferenceRecordingStatusCallback != null) form.put("ConferenceRecordingStatusCallback", conferenceRecordingStatusCallback);
        if (conferenceRecordingStatusCallbackMethod != null) form.put("ConferenceRecordingStatusCallbackMethod", conferenceRecordingStatusCallbackMethod);
        if (conferenceRecordingStatusCallbackEvent != null) form.put("ConferenceRecordingStatusCallbackEvent", conferenceRecordingStatusCallbackEvent);
        if (machineDetection != null) form.put("MachineDetection", machineDetection);
        if (machineDetectionTimeout != null) form.put("MachineDetectionTimeout", machineDetectionTimeout);
        if (machineDetectionSpeechThreshold != null) form.put("MachineDetectionSpeechThreshold", machineDetectionSpeechThreshold);
        if (machineDetectionSpeechEndThreshold != null) form.put("MachineDetectionSpeechEndThreshold", machineDetectionSpeechEndThreshold);
        if (machineDetectionSilenceTimeout != null) form.put("MachineDetectionSilenceTimeout", machineDetectionSilenceTimeout);
        if (amdStatusCallback != null) form.put("AmdStatusCallback", amdStatusCallback);
        if (amdStatusCallbackMethod != null) form.put("AmdStatusCallbackMethod", amdStatusCallbackMethod);
        return form;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String from;
        private String to;
        private String byoc;
        private String label;
        private Boolean muted;
        private Boolean startConferenceOnEnter;
        private Boolean endConferenceOnExit;
        private Integer timeout;
        private String statusCallback;
        private String statusCallbackMethod;
        private String statusCallbackEvent;
        private String conferenceStatusCallback;
        private String conferenceStatusCallbackMethod;
        private String conferenceStatusCallbackEvent;
        private String callSidToCoach;
        private String clientNotificationUrl;
        private Boolean coaching;
        private Integer timeLimit;
        private String beep;
        private String waitUrl;
        private String waitMethod;
        private Integer maxParticipants;
        private Boolean record;
        private String recordingChannels;
        private String recordingStatusCallback;
        private String recordingStatusCallbackMethod;
        private String recordingTrack;
        private String trim;
        private String conferenceRecord;
        private String conferenceTrim;
        private String conferenceRecordingStatusCallback;
        private String conferenceRecordingStatusCallbackMethod;
        private List<String> conferenceRecordingStatusCallbackEvent;
        private String machineDetection;
        private Integer machineDetectionTimeout;
        private Integer machineDetectionSpeechThreshold;
        private Integer machineDetectionSpeechEndThreshold;
        private Integer machineDetectionSilenceTimeout;
        private String amdStatusCallback;
        private String amdStatusCallbackMethod;

        public Builder from(String v) { this.from = v; return this; }
        public Builder to(String v) { this.to = v; return this; }
        /** {@code Byoc}: BYOC trunk SID used when {@code To} is a telephone number */
        public Builder byoc(String v) { this.byoc = v; return this; }
        public Builder label(String v) { this.label = v; return this; }
        public Builder muted(Boolean v) { this.muted = v; return this; }
        public Builder startConferenceOnEnter(Boolean v) { this.startConferenceOnEnter = v; return this; }
        public Builder endConferenceOnExit(Boolean v) { this.endConferenceOnExit = v; return this; }
        public Builder timeout(Integer v) { this.timeout = v; return this; }
        public Builder statusCallback(String v) { this.statusCallback = v; return this; }
        public Builder statusCallbackMethod(String v) { this.statusCallbackMethod = v; return this; }
        public Builder statusCallbackEvent(String v) { this.statusCallbackEvent = v; return this; }
        /** {@code ConferenceStatusCallback}: the participant's conference lifecycle webhook */
        public Builder conferenceStatusCallback(String v) { this.conferenceStatusCallback = v; return this; }
        /** {@code ConferenceStatusCallbackMethod}: one of {@code GET}, {@code POST} */
        public Builder conferenceStatusCallbackMethod(String v) { this.conferenceStatusCallbackMethod = v; return this; }
        /** {@code ConferenceStatusCallbackEvent}: space- or comma-separated conference event filter */
        public Builder conferenceStatusCallbackEvent(String v) { this.conferenceStatusCallbackEvent = v; return this; }
        public Builder callSidToCoach(String v) { this.callSidToCoach = v; return this; }
        public Builder clientNotificationUrl(String v) { this.clientNotificationUrl = v; return this; }
        public Builder coaching(Boolean v) { this.coaching = v; return this; }
        public Builder timeLimit(Integer v) { this.timeLimit = v; return this; }
        /** {@code Beep}: {@code true}, {@code false}, {@code onEnter} or {@code onExit} */
        public Builder beep(String v) { this.beep = v; return this; }
        /** {@code WaitUrl}: played or run while the conference waits to start; empty plays nothing */
        public Builder waitUrl(String v) { this.waitUrl = v; return this; }
        /** {@code WaitMethod}: one of {@code GET}, {@code POST} */
        public Builder waitMethod(String v) { this.waitMethod = v; return this; }
        /** {@code MaxParticipants}: 2-250; applies when this participant creates the conference */
        public Builder maxParticipants(Integer v) { this.maxParticipants = v; return this; }
        /** {@code Record}: record the participant's call */
        public Builder record(Boolean v) { this.record = v; return this; }
        /** {@code RecordingChannels}: {@code mono} or {@code dual} */
        public Builder recordingChannels(String v) { this.recordingChannels = v; return this; }
        /** {@code RecordingStatusCallback}: participant recording status webhook */
        public Builder recordingStatusCallback(String v) { this.recordingStatusCallback = v; return this; }
        /** {@code RecordingStatusCallbackMethod}: one of {@code GET}, {@code POST} */
        public Builder recordingStatusCallbackMethod(String v) { this.recordingStatusCallbackMethod = v; return this; }
        /** {@code RecordingTrack}: {@code inbound}, {@code outbound} or {@code both} */
        public Builder recordingTrack(String v) { this.recordingTrack = v; return this; }
        /** {@code Trim}: {@code trim-silence} or {@code do-not-trim} for the participant recording */
        public Builder trim(String v) { this.trim = v; return this; }
        /** {@code ConferenceRecord}: {@code true}, {@code false}, {@code record-from-start} or {@code do-not-record} */
        public Builder conferenceRecord(String v) { this.conferenceRecord = v; return this; }
        /** {@code ConferenceTrim}: {@code trim-silence} or {@code do-not-trim} */
        public Builder conferenceTrim(String v) { this.conferenceTrim = v; return this; }
        /** {@code ConferenceRecordingStatusCallback}: conference recording status webhook */
        public Builder conferenceRecordingStatusCallback(String v) { this.conferenceRecordingStatusCallback = v; return this; }
        /** {@code ConferenceRecordingStatusCallbackMethod}: one of {@code GET}, {@code POST} */
        public Builder conferenceRecordingStatusCallbackMethod(String v) { this.conferenceRecordingStatusCallbackMethod = v; return this; }
        /** {@code ConferenceRecordingStatusCallbackEvent}: events to report ({@code in-progress}, {@code completed}, {@code failed}, {@code absent}); one form key per value */
        public Builder conferenceRecordingStatusCallbackEvent(List<String> v) { this.conferenceRecordingStatusCallbackEvent = v; return this; }
        /** {@code MachineDetection}: {@code Enable} or {@code DetectMessageEnd} */
        public Builder machineDetection(String v) { this.machineDetection = v; return this; }
        /** {@code MachineDetectionTimeout}: seconds to attempt detection */
        public Builder machineDetectionTimeout(Integer v) { this.machineDetectionTimeout = v; return this; }
        /** {@code MachineDetectionSpeechThreshold}: milliseconds (1000-6000) */
        public Builder machineDetectionSpeechThreshold(Integer v) { this.machineDetectionSpeechThreshold = v; return this; }
        /** {@code MachineDetectionSpeechEndThreshold}: milliseconds (500-5000) */
        public Builder machineDetectionSpeechEndThreshold(Integer v) { this.machineDetectionSpeechEndThreshold = v; return this; }
        /** {@code MachineDetectionSilenceTimeout}: milliseconds (2000-10000) */
        public Builder machineDetectionSilenceTimeout(Integer v) { this.machineDetectionSilenceTimeout = v; return this; }
        /** {@code AmdStatusCallback}: receives the asynchronous {@code AnsweredBy} verdict */
        public Builder amdStatusCallback(String v) { this.amdStatusCallback = v; return this; }
        /** {@code AmdStatusCallbackMethod}: one of {@code GET}, {@code POST} */
        public Builder amdStatusCallbackMethod(String v) { this.amdStatusCallbackMethod = v; return this; }

        public CreateParticipantRequest build() {
            return new CreateParticipantRequest(this);
        }
    }
}
