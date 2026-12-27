package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;
import java.util.Set;
public final class PhishingWarningFormatter {
    public String format(PhishingWarning warning) {
        if (warning == null) throw new IllegalArgumentException("warning is required");
        Set<PhishingSignal> signals = warning.getSignals();
        if (signals.contains(PhishingSignal.PASSWORD_REQUEST) || signals.contains(PhishingSignal.VERIFICATION_CODE_REQUEST))
            return "Security warning: never share your password or verification code in chat.";
        if (signals.contains(PhishingSignal.VERIFICATION_IMPERSONATION))
            return "Security warning: this message may be impersonating the server's verification team.";
        if (signals.contains(PhishingSignal.URGENT_ACCOUNT_THREAT))
            return "Security warning: urgent account-threat messages may be deceptive.";
        return "Security warning: this message came from a sender not marked as trusted.";
    }
}