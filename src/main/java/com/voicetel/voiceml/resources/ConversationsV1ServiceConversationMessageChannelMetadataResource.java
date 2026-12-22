package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.ConversationsV1ConversationMessageChannelMetadata;

/** Read-only operations on a service-scoped Conversation Message's ChannelMetadata. */
public final class ConversationsV1ServiceConversationMessageChannelMetadataResource extends BaseResource {

    private final String chatServiceSid;
    private final String conversationSid;
    private final String messageSid;

    public ConversationsV1ServiceConversationMessageChannelMetadataResource(Transport transport,
                                                                             String chatServiceSid,
                                                                             String conversationSid,
                                                                             String messageSid) {
        super(transport);
        this.chatServiceSid = chatServiceSid;
        this.conversationSid = conversationSid;
        this.messageSid = messageSid;
    }

    public ConversationsV1ConversationMessageChannelMetadata fetch() {
        String path = "/v1/Services/" + seg(chatServiceSid)
                + "/Conversations/" + seg(conversationSid)
                + "/Messages/" + seg(messageSid) + "/ChannelMetadata";
        return decode(transport.request("GET", path, null, null),
                ConversationsV1ConversationMessageChannelMetadata.class);
    }
}
