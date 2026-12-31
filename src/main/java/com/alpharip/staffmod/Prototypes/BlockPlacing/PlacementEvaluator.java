package com.alpharip.staffmod.prototypes.blockplacing;
/** First matching rule wins; otherwise the configured fallback is used. */
public final class PlacementEvaluator  {
    private final PlacementRuleRegistry rules;
    private final PlacementRuleMatcher matcher;
    public PlacementEvaluator(PlacementRuleRegistry r,PlacementRuleMatcher m) {
        rules=r;
        matcher=m;

    }
    public PlacementResult evaluate(PlacementContext c,PlacementDecision fallback) {
        for(PlacementRule r:rules.ordered())if(matcher.matches(r,c))return new PlacementResult(r.decision,r.id,r.reason);
        return new PlacementResult(fallback,null,"No rule matched; configured fallback applied.");

    }

}
