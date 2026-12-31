package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleExplanation {
    public String explain(DropRule r) {
        return r.getName()+" ["+r.getId()+"] priority="+r.getPriority()+" decision="+r.getDecision()+" item="+r.getItemId()+" category="+r.getCategory()+" amount="+r.getMinAmount()+".."+r.getMaxAmount()+" reason="+r.getReason();
    }
}
