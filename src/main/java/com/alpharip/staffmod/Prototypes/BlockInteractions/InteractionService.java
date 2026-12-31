package com.alpharip.staffmod.prototypes.blockinteractions;

public final class InteractionService {
    private final InteractionSettings settings;
    private final InteractionEvaluator evaluator;
    private final InteractionPermission permission;
    private final InteractionAuditLog audit;
    private final InteractionRateLimiter limiter;

    public InteractionService(InteractionSettings settings, InteractionEvaluator evaluator,
            InteractionPermission permission, InteractionAuditLog audit, InteractionRateLimiter limiter) {
        if (settings == null || evaluator == null || permission == null || audit == null || limiter == null) {
            throw new IllegalArgumentException("All interaction service dependencies are required.");
        }
        this.settings = settings;
        this.evaluator = evaluator;
        this.permission = permission;
        this.audit = audit;
        this.limiter = limiter;
    }

    public InteractionResult evaluate(InteractionContext context) {
        if (!settings.isEnabled()) {
            return new InteractionResult(InteractionDecision.ALLOW,
                    InteractionReason.MODULE_DISABLED, null, "Interaction policy is disabled.");
        }
        if (context == null || !context.isValid()) {
            return evaluator.evaluate(context, settings.isDefaultAllow());
        }

        InteractionResult result;
        if (permission.canBypass(context.getActor().getId())) {
            result = new InteractionResult(InteractionDecision.ALLOW,
                    InteractionReason.BYPASS, null, "Explicit bypass permission granted.");
        } else if (!limiter.allow(context)) {
            result = new InteractionResult(InteractionDecision.DENY,
                    InteractionReason.RATE_LIMITED, null, "Interaction rate limit reached.");
        } else {
            result = evaluator.evaluate(context, settings.isDefaultAllow());
        }
        if ((result.isAllowed() && settings.isAuditAllowed())
                || (!result.isAllowed() && settings.isAuditDenied())) {
            audit.append(new InteractionAuditEntry(context, result));
        }
        return result;
    }
}
