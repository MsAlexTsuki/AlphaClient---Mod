package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseRuleExplanation {
    public String explain(UseRule r) {
        return r.getName()+" ["+r.getId()+"] priority="+r.getPriority()+" decision="+r.getDecision()+" item="+r.getItem()+" action="+r.getAction()+" target="+r.getTargetType()+" amount="+r.getMin()+".."+r.getMax()+" reason="+r.getReason();
    }
}
