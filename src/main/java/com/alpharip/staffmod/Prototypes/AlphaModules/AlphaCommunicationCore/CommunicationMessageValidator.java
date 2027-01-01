package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** Validation rules shared by message creation and service submission. */
public class CommunicationMessageValidator {
    public static final int MAX_CONTENT_LENGTH = 500;

    public String validate(CommunicationChannel channel, CommunicationMessageType type,
            CommunicationMessagePriority priority, CommunicationIdentity sender, String content) {
        if (channel == null) return "A channel is required.";
        if (type == null) return "A message type is required.";
        if (priority == null) return "A priority is required.";
        if (sender == null) return "A sender is required.";
        if (sender.getId().trim().isEmpty()) return "Sender ID cannot be empty.";
        if (sender.getDisplayName().trim().isEmpty()) return "Sender name cannot be empty.";
        if (content == null || content.trim().isEmpty()) return "Message content cannot be empty.";
        if (content.length() > MAX_CONTENT_LENGTH) return "Message content exceeds 500 characters.";
        return null;
    }
}
