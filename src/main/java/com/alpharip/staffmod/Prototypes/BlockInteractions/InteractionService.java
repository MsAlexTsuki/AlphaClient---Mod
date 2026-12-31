package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionService {
    private final InteractionSettings settings;
    private final InteractionEvaluator evaluator;
    private final InteractionPermission permission;
    private final InteractionAuditLog audit;
    private final InteractionRateLimiter limiter;
    public InteractionService(InteractionSettings s, InteractionEvaluator e, InteractionPermission p, InteractionAuditLog a, InteractionRateLimiter l) {
        settings=s;
        evaluator=e;
        permission=p;
        audit=a;
        limiter=l;
    }
    public InteractionResult evaluate(InteractionContext c) {
        if(!settings.isEnabled())return new InteractionResult(InteractionDecision.ALLOW, InteractionReason.MODULE_DISABLED, null, "Module disabled");
        if(c==null||!c.isValid())return evaluator.evaluate(c, settings.isDefaultAllow());
        if(permission.canBypass(c.getActor().getId()))return new InteractionResult(InteractionDecision.ALLOW, InteractionReason.BYPASS, null, "Permission bypass");
        if(!limiter.allow(c))return new InteractionResult(InteractionDecision.DENY, InteractionReason.RATE_LIMITED, null, "Interaction rate limited");
        InteractionResult r=evaluator.evaluate(c, settings.isDefaultAllow());
        if((r.isAllowed()&&settings.isAuditAllowed())||(!r.isAllowed()&&settings.isAuditDenied()))audit.append(new InteractionAuditEntry(c, r));
        return r;
    }
}
