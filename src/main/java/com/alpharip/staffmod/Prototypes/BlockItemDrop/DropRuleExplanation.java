package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Creates a readable explanation of one rule's configured scope and outcome. */
public final class DropRuleExplanation {
    public String explain(DropRule rule) {
        if (rule == null) {
            return "Drop rule: unavailable";
        }

        return rule.getName()
                + " [" + rule.getId() + "]"
                + " priority=" + rule.getPriority()
                + " decision=" + rule.getDecision()
                + " item=" + rule.getItemId()
                + " category=" + rule.getCategory()
                + " amount=" + rule.getMinAmount() + ".." + rule.getMaxAmount()
                + " reason=" + rule.getReason();
    }
}
