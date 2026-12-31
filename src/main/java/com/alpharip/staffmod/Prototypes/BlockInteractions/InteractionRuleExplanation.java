package com.alpharip.staffmod.prototypes.blockinteractions;

/** Produces a readable summary of one configured block-interaction rule. */
public final class InteractionRuleExplanation {
    public String explain(InteractionRule rule) {
        if (rule == null) {
            return "Block interaction rule: unavailable";
        }

        return rule.getName()
                + " [" + rule.getId() + "]"
                + " priority=" + rule.getPriority()
                + " action=" + rule.getAction()
                + " decision=" + rule.getDecision()
                + " reason=" + rule.getReason();
    }
}
