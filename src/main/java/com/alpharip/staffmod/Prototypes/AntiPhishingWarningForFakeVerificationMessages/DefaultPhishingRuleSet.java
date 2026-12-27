package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.ArrayList;
import java.util.List;

public final class DefaultPhishingRuleSet {
    private DefaultPhishingRuleSet() { }

    public static PhishingRuleSet create() {
        List<PhishingRule> rules = new ArrayList<PhishingRule>();
        rules.add(new UntrustedSenderRule());
        rules.add(new PasswordRequestRule());
        rules.add(new VerificationCodeRequestRule());
        rules.add(new VerificationImpersonationRule());
        rules.add(new UrgentAccountThreatRule());
        return new PhishingRuleSet(rules);
    }
}
