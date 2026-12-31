package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropService {
    private final DropSettings settings;
    private final DropEvaluator evaluator;
    private final DropPermission permission;
    private final DropAuditLog audit;
    private final DropRateLimiter limiter;
    public DropService(DropSettings s, DropEvaluator e, DropPermission p, DropAuditLog a, DropRateLimiter l) {
        settings=s;
        evaluator=e;
        permission=p;
        audit=a;
        limiter=l;
    }
    public DropResult evaluate(DropContext c) {
        if(!settings.isEnabled())return new DropResult(DropDecision.ALLOW, DropReason.MODULE_DISABLED, null, "Drop policy disabled");
        if(c==null||!c.isValid())return evaluator.evaluate(c, settings.isDefaultAllow());
        if(permission.canBypass(c.getActor().getId()))return new DropResult(DropDecision.ALLOW, DropReason.PERMISSION_BYPASS, null, "Permission bypass");
        if(!limiter.allow(c))return new DropResult(DropDecision.DENY, DropReason.RATE_LIMITED, null, "Drop rate limited");
        DropResult r=evaluator.evaluate(c, settings.isDefaultAllow());
        if((r.isAllowed()&&settings.isAuditAllowed())||(!r.isAllowed()&&settings.isAuditDenied()))audit.append(new DropAuditEntry(c, r));
        return r;
    }
}
