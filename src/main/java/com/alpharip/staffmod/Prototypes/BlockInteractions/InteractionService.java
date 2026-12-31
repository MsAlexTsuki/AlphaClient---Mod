package com.alpharip.staffmod.prototypes.blockinteractions;

/** Coordinates interaction policy, bypass permissions, cooldown and audit logging. */
public final class InteractionService {
    private InteractionSettings settings;
    private final InteractionEvaluator evaluator;
    private final InteractionPermission permission;
    private final InteractionAuditLog audit;
    private final InteractionRateLimiter limiter;

    public InteractionService(
            InteractionSettings settings,
            InteractionEvaluator evaluator,
            InteractionPermission permission,
            InteractionAuditLog audit,
            InteractionRateLimiter limiter) {
        if (settings == null || evaluator == null || audit == null || limiter == null) {
            throw new IllegalArgumentException("Interaction service dependencies are required.");
        }
        this.settings = settings;
        this.evaluator = evaluator;
        this.permission = permission == null
                ? new DenyByDefaultInteractionPermission()
                : permission;
        this.audit = audit;
        this.limiter = limiter;
    }

    public synchronized InteractionResult evaluate(InteractionContext context) {
        if (!settings.isEnabled()) {
            return new InteractionResult(
                    InteractionDecision.ALLOW,
                    InteractionReason.MODULE_DISABLED,
                    null,
                    "Module disabled");
        }

        if (context == null || !context.isValid()) {
            return evaluator.evaluate(context, settings.isDefaultAllow());
        }

        if (permission.canBypass(context.getActor().getId())) {
            InteractionResult bypass = new InteractionResult(
                    InteractionDecision.ALLOW,
                    InteractionReason.BYPASS,
                    null,
                    "Permission bypass");
            recordAudit(context, bypass);
            return bypass;
        }

        if (!limiter.allow(context)) {
            InteractionResult limited = new InteractionResult(
                    InteractionDecision.DENY,
                    InteractionReason.RATE_LIMITED,
                    null,
                    "Interaction rate limited");
            recordAudit(context, limited);
            return limited;
        }

        InteractionResult result = evaluator.evaluate(context, settings.isDefaultAllow());
        recordAudit(context, result);
        return result;
    }

    public synchronized void updateSettings(InteractionSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Settings are required.");
        }
        settings = replacement;
        limiter.setIntervalMillis(replacement.getCooldownMillis());
    }

    public synchronized InteractionSettings getSettings() {
        return settings;
    }

    private void recordAudit(InteractionContext context, InteractionResult result) {
        if ((result.isAllowed() && settings.isAuditAllowed())
                || (!result.isAllowed() && settings.isAuditDenied())) {
            audit.append(new InteractionAuditEntry(context, result));
        }
    }
}
