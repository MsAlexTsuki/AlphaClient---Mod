package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropModule {
    private final DropSettings settings;
    private final DropRuleRegistry rules=new DropRuleRegistry();
    private final DropAuditLog audit;
    private final DropService service;
    private final DropEventBridge bridge;
    public DropModule(DropSettings s, DropPermission p) {
        if(s==null||p==null)throw new IllegalArgumentException();
        settings=s;
        audit=new InMemoryDropAuditLog(s.getHistoryLimit());
        service=new DropService(s, new DropEvaluator(rules, new DropRuleMatcher()), p, audit, new DropRateLimiter(s.getCooldownMillis()));
        bridge=new DropEventBridge(new DropEventAdapter(), service);
    }
    public DropRuleRegistry getRules() {
        return rules;
    }
    public DropAuditLog getAudit() {
        return audit;
    }
    public DropService getService() {
        return service;
    }
    public DropEventBridge getBridge() {
        return bridge;
    }
    public DropSnapshot snapshot() {
        return new DropSnapshot(settings, rules.ordered(), audit.snapshot());
    }
}
