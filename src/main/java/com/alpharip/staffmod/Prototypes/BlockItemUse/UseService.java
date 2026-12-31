package com.alpharip.staffmod.prototypes.blockitemuse;

public final class UseService {
    private UseSettings settings;
    private final UseEvaluator evaluator;
    private final UsePermission permission;
    private final UseAuditLog audit;
    private UseRateLimiter limiter;

    public UseService(UseSettings settings, UseEvaluator evaluator, UsePermission permission,
            UseAuditLog audit, UseRateLimiter limiter) {
        if (settings == null || evaluator == null || audit == null || limiter == null) {
            throw new IllegalArgumentException("Use service dependencies are required.");
        }
        this.settings = settings;
        this.evaluator = evaluator;
        this.permission = permission == null ? new DenyByDefaultUsePermission() : permission;
        this.audit = audit;
        this.limiter = limiter;
    }

    public synchronized UseResult evaluate(UseContext context) {
        if (!settings.isEnabled()) {
            return new UseResult(UseDecision.ALLOW, UseReason.MODULE_DISABLED, null, "Policy disabled.");
        }
        if (context == null || !context.isValid()) {
            return evaluator.evaluate(context, settings.isDefaultAllow());
        }
        UseResult result;
        if (permission.canBypass(context.getActor().getId())) {
            result = new UseResult(UseDecision.ALLOW, UseReason.PERMISSION_BYPASS,
                    null, "Permission bypass granted.");
        } else if (!limiter.allow(context)) {
            result = new UseResult(UseDecision.DENY, UseReason.RATE_LIMITED,
                    null, "Item-use rate limit reached.");
        } else {
            result = evaluator.evaluate(context, settings.isDefaultAllow());
        }
        if ((result.isAllowed() && settings.isAuditAllowed())
                || (!result.isAllowed() && settings.isAuditDenied())) {
            audit.append(new UseAuditEntry(context, result));
        }
        return result;
    }

    public synchronized void updateSettings(UseSettings replacement) {
        if (replacement == null) throw new IllegalArgumentException("Settings are required.");
        settings = replacement;
        limiter = new UseRateLimiter(replacement.getCooldown());
    }
}
