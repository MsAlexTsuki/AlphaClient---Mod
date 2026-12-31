package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.List;

/** Evaluates ordered rules using first-match-wins semantics. */
public final class AttackRestrictionEvaluator {
    public AttackRestrictionResult evaluate(
            AttackContext context,
            AttackRestrictionSettings settings,
            List<AttackRestrictionRule> rules) {
        if (context == null || !context.isValid()) {
            return new AttackRestrictionResult(
                    AttackDecision.BLOCK,
                    AttackBlockReason.INVALID_CONTEXT,
                    "",
                    "Missing or invalid attack context.",
                    null);
        }

        if (settings == null || !settings.isEnabled()) {
            return new AttackRestrictionResult(
                    AttackDecision.ALLOW,
                    AttackBlockReason.DISABLED,
                    "",
                    "Restrictions disabled.",
                    null);
        }

        if (rules != null) {
            for (AttackRestrictionRule rule : rules) {
                if (rule != null && rule.isEnabled() && rule.matches(context)) {
                    return new AttackRestrictionResult(
                            rule.getDecision(),
                            AttackBlockReason.RULE_MATCH,
                            rule.getId(),
                            rule.getReason(),
                            null);
                }
            }
        }

        AttackDecision decision = settings.isDefaultAllow()
                ? AttackDecision.ALLOW
                : AttackDecision.BLOCK;
        String message = settings.isDefaultAllow()
                ? "No rule matched; allowed by default."
                : "No rule matched; blocked by default.";

        return new AttackRestrictionResult(
                decision,
                AttackBlockReason.NO_MATCH,
                "",
                message,
                null);
    }
}
