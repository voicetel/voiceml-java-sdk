package com.voicetel.voiceml.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A single fetched notification: the {@link Notification} fields plus the stored request and
 * response detail, which list rows omit. Each detail field is {@code null} when nothing was stored.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class NotificationFetch extends Notification {

    @JsonProperty("request_variables")
    private String requestVariables;

    @JsonProperty("response_body")
    private String responseBody;

    @JsonProperty("response_headers")
    private String responseHeaders;

    /** @return the {@code request_variables} field, or {@code null} when not stored */
    public String getRequestVariables() {
        return requestVariables;
    }

    /** @param requestVariables the {@code request_variables} field */
    public void setRequestVariables(String requestVariables) {
        this.requestVariables = requestVariables;
    }

    /** @return the {@code response_body} field, or {@code null} when not stored */
    public String getResponseBody() {
        return responseBody;
    }

    /** @param responseBody the {@code response_body} field */
    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    /** @return the {@code response_headers} field, or {@code null} when not stored */
    public String getResponseHeaders() {
        return responseHeaders;
    }

    /** @param responseHeaders the {@code response_headers} field */
    public void setResponseHeaders(String responseHeaders) {
        this.responseHeaders = responseHeaders;
    }
}
