package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropEvaluator {
    private final DropRuleRegistry registry;
    private final DropRuleMatcher matcher;
    public DropEvaluator(DropRuleRegistry r, DropRuleMatcher m) {
        registry=r;
        matcher=m;
    }
    public DropResult evaluate(DropContext c, boolean fallback) {
        if(c==null||!c.isValid())return new DropResult(DropDecision.DENY, DropReason.INVALID_CONTEXT, null, "Invalid drop context");
        for(DropRule r:registry.ordered())if(matcher.matches(r, c))return new DropResult(r.getDecision(), r.getDecision()==DropDecision.ALLOW?DropReason.MATCHED_ALLOW_RULE:DropReason.MATCHED_DENY_RULE, r.getId(), r.getReason());
        return new DropResult(fallback?DropDecision.ALLOW:DropDecision.DENY, DropReason.NO_MATCH_DEFAULT, null, "No drop rule matched");
    }
}
