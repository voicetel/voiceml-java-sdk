package com.voicetel.voiceml.models;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Query params for {@code GET /v1/Services/{ChatServiceSid}/Bindings}. */
public final class ListConversationsV1ServiceBindingsParams {

    private final List<String> bindingType;
    private final List<String> identity;
    private final Integer pageSize;
    private final Integer page;
    private final String pageToken;

    private ListConversationsV1ServiceBindingsParams(Builder b) {
        this.bindingType = b.bindingType;
        this.identity = b.identity;
        this.pageSize = b.pageSize;
        this.page = b.page;
        this.pageToken = b.pageToken;
    }

    public Map<String, Object> toQuery() {
        Map<String, Object> q = new LinkedHashMap<>();
        if (bindingType != null) q.put("BindingType", bindingType);
        if (identity != null) q.put("Identity", identity);
        if (pageSize != null) q.put("PageSize", pageSize);
        if (page != null) q.put("Page", page);
        if (pageToken != null) q.put("PageToken", pageToken);
        return q;
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private List<String> bindingType;
        private List<String> identity;
        private Integer pageSize;
        private Integer page;
        private String pageToken;
        public Builder bindingType(List<String> values) { this.bindingType = values; return this; }
        public Builder identity(List<String> values) { this.identity = values; return this; }
        public Builder pageSize(Integer v) { this.pageSize = v; return this; }
        /** {@code Page}: zero-based page number. */
        public Builder page(Integer v) { this.page = v; return this; }
        /** {@code PageToken} from a previous page's {@code next_page_url}. */
        public Builder pageToken(String s) { this.pageToken = s; return this; }
        public ListConversationsV1ServiceBindingsParams build() {
            return new ListConversationsV1ServiceBindingsParams(this);
        }
    }
}
