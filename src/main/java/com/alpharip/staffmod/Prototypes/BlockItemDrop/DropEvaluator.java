package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Applies the first matching enabled rule, then the configured fallback decision. */
public final class DropEvaluator {
    private final DropRuleRegistry registry;
    private final DropRuleMatcher matcher;

    public DropEvaluator(DropRuleRegistry registry, DropRuleMatcher matcher) {
        if (registry == null || matcher == null) {
            throw new IllegalArgumentException("Drop evaluator dependencies are required.");
        }
        this.registry = registry;
        this.matcher = matcher;
    }

    public DropResult evaluate(DropContext context, boolean defaultAllow) {
        if (context == null || !context.isValid()) {
            return new DropResult(
                    DropDecision.DENY,
                    DropReason.INVALID_CONTEXT,
                    null,
                    "Invalid drop context");
        }

        for (DropRule rule : registry.ordered()) {
            if (!matcher.matches(rule, context)) {
                continue;
            }

            DropReason reason = rule.getDecision() == DropDecision.ALLOW
                    ? DropReason.MATCHED_ALLOW_RULE
                    : DropReason.MATCHED_DENY_RULE;
            return new DropResult(
                    rule.getDecision(),
                    reason,
                    rule.getId(),
                    rule.getReason());
        }

        DropDecision decision = defaultAllow ? DropDecision.ALLOW : DropDecision.DENY;
        return new DropResult(
                decision,
                DropReason.NO_MATCH_DEFAULT,
                null,
                "No drop rule matched");
    }
}
