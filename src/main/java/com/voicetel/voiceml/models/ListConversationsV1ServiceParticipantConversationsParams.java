package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.Map;

/** Query params for {@code GET /v1/Services/{ChatServiceSid}/ParticipantConversations}. */
public final class ListConversationsV1ServiceParticipantConversationsParams {

    private final String identity;
    private final String address;
    private final Integer pageSize;
    private final Integer page;
    private final String pageToken;

    private ListConversationsV1ServiceParticipantConversationsParams(Builder b) {
        this.identity = b.identity;
        this.address = b.address;
        this.pageSize = b.pageSize;
        this.page = b.page;
        this.pageToken = b.pageToken;
    }

    public Map<String, Object> toQuery() {
        Map<String, Object> q = new LinkedHashMap<>();
        if (identity != null) q.put("Identity", identity);
        if (address != null) q.put("Address", address);
        if (pageSize != null) q.put("PageSize", pageSize);
        if (page != null) q.put("Page", page);
        if (pageToken != null) q.put("PageToken", pageToken);
        return q;
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String identity;
        private String address;
        private Integer pageSize;
        private Integer page;
        private String pageToken;
        public Builder identity(String s) { this.identity = s; return this; }
        public Builder address(String s) { this.address = s; return this; }
        public Builder pageSize(Integer v) { this.pageSize = v; return this; }
        /** {@code Page}: zero-based page number. */
        public Builder page(Integer v) { this.page = v; return this; }
        /** {@code PageToken} from a previous page's {@code next_page_url}. */
        public Builder pageToken(String s) { this.pageToken = s; return this; }
        public ListConversationsV1ServiceParticipantConversationsParams build() {
            return new ListConversationsV1ServiceParticipantConversationsParams(this);
        }
    }
}
