package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PhishingRuleSet {
    private final List<PhishingRule> rules;

    public PhishingRuleSet(List<PhishingRule> rules) {
        if (rules == null) throw new IllegalArgumentException("rules are required");
        List<PhishingRule> copy = new ArrayList<PhishingRule>();
        for (PhishingRule rule : rules) {
            if (rule == null) throw new IllegalArgumentException("rule cannot be null");
            copy.add(rule);
        }
        this.rules = Collections.unmodifiableList(copy);
    }

    public List<PhishingRule> getRules() { return rules; }
}
