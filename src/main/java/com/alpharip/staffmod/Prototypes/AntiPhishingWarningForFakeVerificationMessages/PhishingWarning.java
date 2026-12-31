package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/** Safe warning record: it deliberately excludes the original chat message text. */
public final class PhishingWarning {
    private final String messageId;
    private final String senderId;
    private final long createdAt;
    private final PhishingSeverity severity;
    private final Set<PhishingSignal> signals;

    public PhishingWarning(PhishingMessageContext message, PhishingAnalysis analysis) {
        if (message == null || analysis == null) throw new IllegalArgumentException("message and analysis are required");
        this.messageId = message.getMessageId();
        this.senderId = message.getSenderId();
        this.createdAt = message.getReceivedAt();
        this.severity = analysis.getSeverity();
        this.signals = Collections.unmodifiableSet(analysis.getSignals().isEmpty()
                ? EnumSet.noneOf(PhishingSignal.class) : EnumSet.copyOf(analysis.getSignals()));
    }

    public String getMessageId() { return messageId; }
    public String getSenderId() { return senderId; }
    public long getCreatedAt() { return createdAt; }
    public PhishingSeverity getSeverity() { return severity; }
    public Set<PhishingSignal> getSignals() { return signals; }
}
