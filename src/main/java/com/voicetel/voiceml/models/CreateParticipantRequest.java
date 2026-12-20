package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Form body for {@code POST /Conferences/{sid}/Participants}. {@code from} and {@code to} are required. */
public final class CreateParticipantRequest {

    private final String from;
    private final String to;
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

    private CreateParticipantRequest(Builder b) {
        this.from = b.from;
        this.to = b.to;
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
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        form.put("From", from);
        form.put("To", to);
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
        return form;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String from;
        private String to;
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

        public Builder from(String v) { this.from = v; return this; }
        public Builder to(String v) { this.to = v; return this; }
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

        public CreateParticipantRequest build() {
            return new CreateParticipantRequest(this);
        }
    }
}
