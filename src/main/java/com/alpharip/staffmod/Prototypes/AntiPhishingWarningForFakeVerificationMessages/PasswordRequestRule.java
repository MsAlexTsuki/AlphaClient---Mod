package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public final class PasswordRequestRule implements PhishingRule {
    public PhishingSignal getSignal() { return PhishingSignal.PASSWORD_REQUEST; }

    public boolean matches(PhishingMessageContext message) {
        if (message == null) return false;
        String text = PhishingTextMatcher.normalize(message.getText());
        boolean mentionsPassword = PhishingTextMatcher.containsAny(text,
                "password", "passphrase", "wachtwoord", "inloggegevens", "login details");
        return mentionsPassword && PhishingTextMatcher.isRequesting(text);
    }
}
