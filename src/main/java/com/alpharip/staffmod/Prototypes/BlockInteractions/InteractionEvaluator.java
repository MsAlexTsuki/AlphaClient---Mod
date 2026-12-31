package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionEvaluator {
    private final InteractionRuleRegistry registry;
    private final InteractionRuleMatcher matcher;
    public InteractionEvaluator(InteractionRuleRegistry r, InteractionRuleMatcher m) {
        registry=r;
        matcher=m;
    }
    public InteractionResult evaluate(InteractionContext c, boolean fallback) {
        if(c==null||!c.isValid())return new InteractionResult(InteractionDecision.DENY, InteractionReason.INVALID_CONTEXT, null, "Invalid context");
        for(InteractionRule r:registry.ordered())if(matcher.matches(r, c))return new InteractionResult(r.getDecision(), r.getDecision()==InteractionDecision.ALLOW?InteractionReason.MATCHED_ALLOW_RULE:InteractionReason.MATCHED_DENY_RULE, r.getId(), r.getReason());
        return new InteractionResult(fallback?InteractionDecision.ALLOW:InteractionDecision.DENY, InteractionReason.NO_MATCH_DEFAULT, null, "No rule matched");
    }
}
