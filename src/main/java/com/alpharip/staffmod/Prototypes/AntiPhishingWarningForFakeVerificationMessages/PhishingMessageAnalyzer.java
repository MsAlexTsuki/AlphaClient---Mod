package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.EnumSet;
import java.util.Set;

public final class PhishingMessageAnalyzer {
    private final PhishingRuleSet ruleSet;

    public PhishingMessageAnalyzer(PhishingRuleSet ruleSet) {
        if (ruleSet == null) throw new IllegalArgumentException("ruleSet is required");
        this.ruleSet = ruleSet;
    }

    public PhishingAnalysis analyze(PhishingMessageContext message) {
        if (message == null) return PhishingAnalysis.noWarning();
        Set<PhishingSignal> signals = EnumSet.noneOf(PhishingSignal.class);
        for (PhishingRule rule : ruleSet.getRules()) {
            if (rule.matches(message)) signals.add(rule.getSignal());
        }
        return new PhishingAnalysis(signals, determineSeverity(signals));
    }

    private PhishingSeverity determineSeverity(Set<PhishingSignal> signals) {
        if (signals.contains(PhishingSignal.PASSWORD_REQUEST)
                || signals.contains(PhishingSignal.VERIFICATION_CODE_REQUEST)) {
            return PhishingSeverity.CRITICAL;
        }
        if (signals.contains(PhishingSignal.VERIFICATION_IMPERSONATION)
                && signals.contains(PhishingSignal.UNTRUSTED_SENDER)) {
            return PhishingSeverity.CRITICAL;
        }
        if (signals.contains(PhishingSignal.VERIFICATION_IMPERSONATION)
                || (signals.contains(PhishingSignal.UNTRUSTED_SENDER)
                && signals.contains(PhishingSignal.URGENT_ACCOUNT_THREAT))) {
            return PhishingSeverity.HIGH;
        }
        if (signals.contains(PhishingSignal.URGENT_ACCOUNT_THREAT)
                || signals.contains(PhishingSignal.UNTRUSTED_SENDER)) {
            return PhishingSeverity.MEDIUM;
        }
        return signals.isEmpty() ? PhishingSeverity.NONE : PhishingSeverity.LOW;
    }
}
