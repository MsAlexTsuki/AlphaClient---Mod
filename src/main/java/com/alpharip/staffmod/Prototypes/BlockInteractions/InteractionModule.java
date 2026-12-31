package com.alpharip.staffmod.prototypes.blockinteractions;

public final class InteractionModule {
    private final InteractionRuleRegistry rules = new InteractionRuleRegistry();
    private final InteractionAuditLog audit;
    private final InteractionSettings settings;
    private final InteractionService service;
    private final InteractionEventBridge bridge;

    public InteractionModule(InteractionSettings settings, InteractionPermission permission) {
        this.settings = settings == null ? InteractionDefaults.settings() : settings;
        InteractionPermission effectivePermission = permission == null
                ? new DenyByDefaultInteractionPermission() : permission;
        this.audit = new InMemoryInteractionAuditLog(this.settings.getHistoryLimit());
        this.service = new InteractionService(this.settings,
                new InteractionEvaluator(rules, new InteractionRuleMatcher()),
                effectivePermission, audit, new InteractionRateLimiter(0L));
        this.bridge = new InteractionEventBridge(new InteractionEventAdapter(), service);
    }

    public InteractionRuleRegistry getRules() { return rules; }
    public InteractionAuditLog getAudit() { return audit; }
    public InteractionService getService() { return service; }
    public InteractionEventBridge getBridge() { return bridge; }

    public InteractionSnapshot snapshot() {
        return new InteractionSnapshot(settings, rules.ordered(), audit.snapshot());
    }
}
