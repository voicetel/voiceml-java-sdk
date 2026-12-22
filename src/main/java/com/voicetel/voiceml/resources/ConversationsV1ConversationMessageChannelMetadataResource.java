package com.voicetel.voiceml.resources;

import com.voicetel.voiceml.Transport;
import com.voicetel.voiceml.models.ConversationsV1ConversationMessageChannelMetadata;

/** Read-only operations on a Conversation Message's ChannelMetadata. */
public final class ConversationsV1ConversationMessageChannelMetadataResource extends BaseResource {

    private final String conversationSid;
    private final String messageSid;

    public ConversationsV1ConversationMessageChannelMetadataResource(Transport transport,
                                                                      String conversationSid,
                                                                      String messageSid) {
        super(transport);
        this.conversationSid = conversationSid;
        this.messageSid = messageSid;
    }

    public ConversationsV1ConversationMessageChannelMetadata fetch() {
        String path = "/v1/Conversations/" + seg(conversationSid)
                + "/Messages/" + seg(messageSid) + "/ChannelMetadata";
        return decode(transport.request("GET", path, null, null),
                ConversationsV1ConversationMessageChannelMetadata.class);
    }
}
