package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public final class VerificationImpersonationRule implements PhishingRule {
    public PhishingSignal getSignal() { return PhishingSignal.VERIFICATION_IMPERSONATION; }

    public boolean matches(PhishingMessageContext message) {
        if (message == null) return false;
        String text = PhishingTextMatcher.normalize(message.getText());
        boolean claimsAuthority = PhishingTextMatcher.containsAny(text,
                "official support", "verification team", "staff team", "server admin",
                "security team", "account team", "official moderator");
        boolean requestsVerification = PhishingTextMatcher.containsAny(text,
                "verify your account", "account verification", "confirm your account",
                "verify ownership", "account check", "verify your identity");
        return claimsAuthority && requestsVerification;
    }
}
