package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleExplanation {
    public String explain(InteractionRule r) {
        return r.getName()+" ["+r.getId()+"] priority="+r.getPriority()+" action="+r.getAction()+" decision="+r.getDecision()+" reason="+r.getReason();
    }
}
