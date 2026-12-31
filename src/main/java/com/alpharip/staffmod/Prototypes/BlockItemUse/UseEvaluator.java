package com.alpharip.staffmod.prototypes.blockitemuse;

/** Evaluates enabled use rules in registry priority order. */
public final class UseEvaluator {
    private final UseRuleRegistry rules;
    private final UseRuleMatcher matcher;

    public UseEvaluator(UseRuleRegistry rules, UseRuleMatcher matcher) {
        if (rules == null || matcher == null) {
            throw new IllegalArgumentException("Rule registry and matcher are required.");
        }
        this.rules = rules;
        this.matcher = matcher;
    }

    public UseResult evaluate(UseContext context, boolean defaultAllow) {
        if (context == null || !context.isValid()) {
            return new UseResult(UseDecision.DENY, UseReason.INVALID_CONTEXT,
                    null, "Invalid item-use context.");
        }
        for (UseRule rule : rules.ordered()) {
            if (rule == null || !matcher.matches(rule, context)) continue;
            if (rule.getDecision() == null) {
                return new UseResult(UseDecision.DENY, UseReason.INVALID_CONTEXT,
                        rule.getId(), "Matched rule has no decision.");
            }
            return new UseResult(rule.getDecision(),
                    rule.getDecision() == UseDecision.ALLOW
                            ? UseReason.MATCHED_ALLOW_RULE : UseReason.MATCHED_DENY_RULE,
                    rule.getId(), rule.getReason());
        }
        return new UseResult(defaultAllow ? UseDecision.ALLOW : UseDecision.DENY,
                UseReason.NO_MATCH_DEFAULT, null,
                defaultAllow ? "No rule matched; allowed by default." : "No rule matched; denied by default.");
    }
}
