package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Coordinates drop policy evaluation, bypass permissions, cooldown and audit logging. */
public final class DropService {
    private DropSettings settings;
    private final DropEvaluator evaluator;
    private final DropPermission permission;
    private final DropAuditLog audit;
    private final DropRateLimiter limiter;

    public DropService(
            DropSettings settings,
            DropEvaluator evaluator,
            DropPermission permission,
            DropAuditLog audit,
            DropRateLimiter limiter) {
        if (settings == null || evaluator == null || permission == null
                || audit == null || limiter == null) {
            throw new IllegalArgumentException("Drop service dependencies are required.");
        }
        this.settings = settings;
        this.evaluator = evaluator;
        this.permission = permission;
        this.audit = audit;
        this.limiter = limiter;
    }

    public synchronized DropResult evaluate(DropContext context) {
        if (!settings.isEnabled()) {
            return new DropResult(
                    DropDecision.ALLOW,
                    DropReason.MODULE_DISABLED,
                    null,
                    "Drop policy disabled");
        }

        if (context == null || !context.isValid()) {
            return evaluator.evaluate(context, settings.isDefaultAllow());
        }

        if (permission.canBypass(context.getActor().getId())) {
            DropResult bypass = new DropResult(
                    DropDecision.ALLOW,
                    DropReason.PERMISSION_BYPASS,
                    null,
                    "Permission bypass");
            recordAudit(context, bypass);
            return bypass;
        }

        if (!limiter.allow(context)) {
            DropResult limited = new DropResult(
                    DropDecision.DENY,
                    DropReason.RATE_LIMITED,
                    null,
                    "Drop rate limited");
            recordAudit(context, limited);
            return limited;
        }

        DropResult result = evaluator.evaluate(context, settings.isDefaultAllow());
        recordAudit(context, result);
        return result;
    }

    public synchronized void updateSettings(DropSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Drop settings are required.");
        }
        settings = replacement;
        limiter.setIntervalMillis(replacement.getCooldownMillis());
    }

    public synchronized DropSettings getSettings() {
        return settings;
    }

    private void recordAudit(DropContext context, DropResult result) {
        if ((result.isAllowed() && settings.isAuditAllowed())
                || (!result.isAllowed() && settings.isAuditDenied())) {
            audit.append(new DropAuditEntry(context, result));
        }
    }
}
