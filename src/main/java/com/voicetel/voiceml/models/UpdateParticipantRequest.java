package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Form body for {@code POST /Conferences/{sid}/Participants/{CallSid}}. Every field is optional;
 * unset fields are omitted.
 */
public final class UpdateParticipantRequest {

    private final Boolean muted;
    private final Boolean hold;
    private final String callSidToCoach;
    private final Boolean coaching;
    private final String announceUrl;
    private final String announceMethod;
    private final String holdUrl;
    private final String holdMethod;
    private final Boolean beepOnExit;
    private final Boolean endConferenceOnExit;

    private UpdateParticipantRequest(Builder b) {
        this.muted = b.muted;
        this.hold = b.hold;
        this.callSidToCoach = b.callSidToCoach;
        this.coaching = b.coaching;
        this.announceUrl = b.announceUrl;
        this.announceMethod = b.announceMethod;
        this.holdUrl = b.holdUrl;
        this.holdMethod = b.holdMethod;
        this.beepOnExit = b.beepOnExit;
        this.endConferenceOnExit = b.endConferenceOnExit;
    }

    public Map<String, Object> toForm() {
        Map<String, Object> form = new LinkedHashMap<>();
        if (muted != null) form.put("Muted", muted);
        if (hold != null) form.put("Hold", hold);
        if (callSidToCoach != null) form.put("CallSidToCoach", callSidToCoach);
        if (coaching != null) form.put("Coaching", coaching);
        if (announceUrl != null) form.put("AnnounceUrl", announceUrl);
        if (announceMethod != null) form.put("AnnounceMethod", announceMethod);
        if (holdUrl != null) form.put("HoldUrl", holdUrl);
        if (holdMethod != null) form.put("HoldMethod", holdMethod);
        if (beepOnExit != null) form.put("BeepOnExit", beepOnExit);
        if (endConferenceOnExit != null) form.put("EndConferenceOnExit", endConferenceOnExit);
        return form;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean muted;
        private Boolean hold;
        private String callSidToCoach;
        private Boolean coaching;
        private String announceUrl;
        private String announceMethod;
        private String holdUrl;
        private String holdMethod;
        private Boolean beepOnExit;
        private Boolean endConferenceOnExit;

        public Builder muted(Boolean v) { this.muted = v; return this; }
        public Builder hold(Boolean v) { this.hold = v; return this; }
        public Builder callSidToCoach(String v) { this.callSidToCoach = v; return this; }
        public Builder coaching(Boolean v) { this.coaching = v; return this; }
        /** {@code AnnounceUrl}: played or run (Play, Say, Pause, Redirect) to the participant; refused before the conference starts and while on hold */
        public Builder announceUrl(String v) { this.announceUrl = v; return this; }
        /** {@code AnnounceMethod}: one of {@code GET}, {@code POST} */
        public Builder announceMethod(String v) { this.announceMethod = v; return this; }
        /** {@code HoldUrl}: played or run (Play, Say, Pause, Redirect) while the participant is on hold */
        public Builder holdUrl(String v) { this.holdUrl = v; return this; }
        /** {@code HoldMethod}: one of {@code GET}, {@code POST} */
        public Builder holdMethod(String v) { this.holdMethod = v; return this; }
        /** {@code BeepOnExit}: beep to the conference when the participant leaves */
        public Builder beepOnExit(Boolean v) { this.beepOnExit = v; return this; }
        /** {@code EndConferenceOnExit}: end the conference when the participant leaves */
        public Builder endConferenceOnExit(Boolean v) { this.endConferenceOnExit = v; return this; }

        public UpdateParticipantRequest build() {
            return new UpdateParticipantRequest(this);
        }
    }
}
