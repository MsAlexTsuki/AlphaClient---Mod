package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public final class UrgentAccountThreatRule implements PhishingRule {
    public PhishingSignal getSignal() { return PhishingSignal.URGENT_ACCOUNT_THREAT; }

    public boolean matches(PhishingMessageContext message) {
        if (message == null) return false;
        String text = PhishingTextMatcher.normalize(message.getText());
        boolean threat = PhishingTextMatcher.containsAny(text,
                "account will be banned", "account will be suspended", "account will be locked",
                "account will be deleted", "account is at risk", "lose access to your account",
                "account expires", "account will expire");
        boolean pressure = PhishingTextMatcher.containsAny(text,
                "immediately", "right now", "within 24 hours", "urgent", "final warning",
                "laatste waarschuwing", "onmiddellijk");
        return threat && pressure;
    }
}
