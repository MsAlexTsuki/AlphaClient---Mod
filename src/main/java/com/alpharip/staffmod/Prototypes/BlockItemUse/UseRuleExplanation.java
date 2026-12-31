package com.alpharip.staffmod.prototypes.blockitemuse;

/** Produces a readable summary of one configured item-use rule. */
public final class UseRuleExplanation {
    public String explain(UseRule rule) {
        if (rule == null) {
            return "Item-use rule: unavailable";
        }

        return rule.getName()
                + " [" + rule.getId() + "]"
                + " priority=" + rule.getPriority()
                + " decision=" + rule.getDecision()
                + " item=" + rule.getItem()
                + " action=" + rule.getAction()
                + " target=" + rule.getTargetType()
                + " amount=" + rule.getMin() + ".." + rule.getMax()
                + " reason=" + rule.getReason();
    }
}
