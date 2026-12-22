package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.ConversationsV1ServiceUserConversation;
import com.voicetel.voiceml.models.ConversationsV1ServiceUserConversationList;
import com.voicetel.voiceml.models.ListPageParams;
import com.voicetel.voiceml.models.UpdateConversationsV1ServiceUserConversationRequest;

import java.util.Map;

/** Operations on a service User's Conversations. */
public final class ConversationsV1ServiceUserConversationsResource extends BaseResource {

    private final String chatServiceSid;
    private final String userSid;

    public ConversationsV1ServiceUserConversationsResource(Transport transport,
                                                            String chatServiceSid,
                                                            String userSid) {
        super(transport);
        this.chatServiceSid = chatServiceSid;
        this.userSid = userSid;
    }

    private String base() {
        return "/v1/Services/" + seg(chatServiceSid) + "/Users/" + seg(userSid) + "/Conversations";
    }

    public ConversationsV1ServiceUserConversationList list(ListPageParams params) {
        Map<String, Object> q = params != null ? params.toQuery() : null;
        return decode(transport.request("GET", base(), q, null),
                ConversationsV1ServiceUserConversationList.class);
    }

    public ConversationsV1ServiceUserConversationList list() { return list(null); }

    public ConversationsV1ServiceUserConversation fetch(String conversationSid) {
        return decode(transport.request("GET", base() + "/" + seg(conversationSid), null, null),
                ConversationsV1ServiceUserConversation.class);
    }

    public ConversationsV1ServiceUserConversation update(String conversationSid,
                                                          UpdateConversationsV1ServiceUserConversationRequest body) {
        Map<String, Object> form = body != null ? body.toForm() : null;
        return decode(transport.request("POST", base() + "/" + seg(conversationSid), null, form),
                ConversationsV1ServiceUserConversation.class);
    }

    public void delete(String conversationSid) {
        transport.request("DELETE", base() + "/" + seg(conversationSid), null, null);
    }
}
