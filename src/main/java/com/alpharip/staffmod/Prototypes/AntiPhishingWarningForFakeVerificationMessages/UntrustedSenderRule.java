package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public final class UntrustedSenderRule implements PhishingRule {
    public PhishingSignal getSignal() { return PhishingSignal.UNTRUSTED_SENDER; }
    public boolean matches(PhishingMessageContext message) {
        return message != null && !message.isSenderTrusted();
    }
}
