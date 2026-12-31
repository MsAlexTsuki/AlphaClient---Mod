package com.alpharip.staffmod.prototypes.blockinteractions;

/** Evaluates ordered interaction rules using first-match-wins semantics. */
public final class InteractionEvaluator {
    private final InteractionRuleRegistry registry;
    private final InteractionRuleMatcher matcher;

    public InteractionEvaluator(InteractionRuleRegistry registry, InteractionRuleMatcher matcher) {
        if (registry == null || matcher == null) {
            throw new IllegalArgumentException("Evaluator dependencies are required.");
        }
        this.registry = registry;
        this.matcher = matcher;
    }

    public InteractionResult evaluate(InteractionContext context, boolean defaultAllow) {
        if (context == null || !context.isValid()) {
            return new InteractionResult(
                    InteractionDecision.DENY,
                    InteractionReason.INVALID_CONTEXT,
                    null,
                    "Invalid context");
        }

        for (InteractionRule rule : registry.ordered()) {
            if (matcher.matches(rule, context)) {
                InteractionReason reason = rule.getDecision() == InteractionDecision.ALLOW
                        ? InteractionReason.MATCHED_ALLOW_RULE
                        : InteractionReason.MATCHED_DENY_RULE;
                return new InteractionResult(
                        rule.getDecision(),
                        reason,
                        rule.getId(),
                        rule.getReason());
            }
        }

        InteractionDecision decision = defaultAllow
                ? InteractionDecision.ALLOW
                : InteractionDecision.DENY;
        return new InteractionResult(
                decision,
                InteractionReason.NO_MATCH_DEFAULT,
                null,
                "No rule matched");
    }
}
