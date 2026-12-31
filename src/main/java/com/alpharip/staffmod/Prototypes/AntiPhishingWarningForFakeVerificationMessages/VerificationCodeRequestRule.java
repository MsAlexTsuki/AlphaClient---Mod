package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public final class VerificationCodeRequestRule implements PhishingRule {
    public PhishingSignal getSignal() { return PhishingSignal.VERIFICATION_CODE_REQUEST; }

    public boolean matches(PhishingMessageContext message) {
        if (message == null) return false;
        String text = PhishingTextMatcher.normalize(message.getText());
        boolean mentionsCode = PhishingTextMatcher.containsAny(text,
                "verification code", "security code", "one-time code", "one time code",
                "2fa code", "authenticator code", "otp", "verificatiecode", "beveiligingscode");
        return mentionsCode && PhishingTextMatcher.isRequesting(text);
    }
}
