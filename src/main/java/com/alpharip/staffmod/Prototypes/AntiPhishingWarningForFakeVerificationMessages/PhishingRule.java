package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public interface PhishingRule {
    PhishingSignal getSignal();
    boolean matches(PhishingMessageContext message);
}
