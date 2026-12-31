package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.List;

/** Applies first-match rules after validating context and policy state. */
public final class ContainerAccessEvaluator {
    private final ContainerAccessRuleMatcher matcher = new ContainerAccessRuleMatcher();

    public ContainerAccessEvaluation evaluate(ContainerAccessContext context,
            ContainerAccessPolicy policy, List<ContainerAccessRule> rules) {
        if (context == null || !context.isValid()) {
            return result(ContainerAccessDecision.DENY, ContainerAccessReason.INVALID_CONTEXT,
                    "", "Invalid container-access context.");
        }
        if (policy == null) {
            return result(ContainerAccessDecision.DENY, ContainerAccessReason.INVALID_CONTEXT,
                    "", "Container-access policy is unavailable.");
        }
        if (!policy.isEnabled()) {
            return result(ContainerAccessDecision.ALLOW, ContainerAccessReason.POLICY_DISABLED,
                    "", "Container-access policy is disabled.");
        }
        if (rules != null) {
            for (ContainerAccessRule rule : rules) {
                if (rule == null || !rule.isEnabled() || !matcher.matches(rule, context)) {
                    continue;
                }
                return result(rule.getDecision(),
                        rule.getDecision() == ContainerAccessDecision.ALLOW
                                ? ContainerAccessReason.RULE_ALLOW : ContainerAccessReason.RULE_DENY,
                        rule.getId(), rule.getMessage());
            }
        }
        ContainerAccessDecision fallback = policy.getFallback();
        if (fallback == null || fallback == ContainerAccessDecision.ABSTAIN) {
            fallback = ContainerAccessDecision.DENY;
        }
        return result(fallback,
                fallback == ContainerAccessDecision.ALLOW
                        ? ContainerAccessReason.DEFAULT_ALLOW : ContainerAccessReason.DEFAULT_DENY,
                "", "No rule matched; configured fallback applied.");
    }

    private ContainerAccessEvaluation result(ContainerAccessDecision decision,
            ContainerAccessReason reason, String id, String message) {
        return new ContainerAccessEvaluation(decision, reason, id, message);
    }
}
