package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionModule {
    private final InteractionRuleRegistry rules=new InteractionRuleRegistry();
    private final InteractionAuditLog audit;
    private final InteractionSettings settings;
    private final InteractionService service;
    private final InteractionEventBridge bridge;
    public InteractionModule(InteractionSettings s, InteractionPermission p) {
        settings=s;
        audit=new InMemoryInteractionAuditLog(s.getHistoryLimit());
        service=new InteractionService(s, new InteractionEvaluator(rules, new InteractionRuleMatcher()), p, audit, new InteractionRateLimiter(0));
        bridge=new InteractionEventBridge(new InteractionEventAdapter(), service);
    }
    public InteractionRuleRegistry getRules() {
        return rules;
    }
    public InteractionAuditLog getAudit() {
        return audit;
    }
    public InteractionService getService() {
        return service;
    }
    public InteractionEventBridge getBridge() {
        return bridge;
    }
    public InteractionSnapshot snapshot() {
        return new InteractionSnapshot(settings, rules.ordered(), audit.snapshot());
    }
}
