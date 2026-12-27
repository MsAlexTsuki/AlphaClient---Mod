package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;
public final class PhishingWarningValidator {
    public boolean isValid(PhishingMessageContext message) {
        return message != null && message.getText() != null && message.getReceivedAt() >= 0L;
    }
    public boolean isValid(PhishingWarningSettings settings) {
        return settings != null && settings.getMinimumSeverity() != null
                && settings.getMinimumSeverity() != PhishingSeverity.NONE;
    }
}