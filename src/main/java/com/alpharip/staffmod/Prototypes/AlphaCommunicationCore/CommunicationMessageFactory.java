package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** Creates validated message envelopes using the local system clock. */
public class CommunicationMessageFactory {
    private final CommunicationMessageValidator validator;

    public CommunicationMessageFactory(CommunicationMessageValidator validator) {
        this.validator = validator == null ? new CommunicationMessageValidator() : validator;
    }

    public CommunicationMessage create(CommunicationChannel channel, CommunicationMessageType type,
            CommunicationMessagePriority priority, CommunicationIdentity sender, String content) {
        String error = validator.validate(channel, type, priority, sender, content);
        if (error != null) throw new IllegalArgumentException(error);
        return new CommunicationMessage(CommunicationMessage.newId(), channel, type,
                priority, sender, content.trim(), System.currentTimeMillis());
    }
}
