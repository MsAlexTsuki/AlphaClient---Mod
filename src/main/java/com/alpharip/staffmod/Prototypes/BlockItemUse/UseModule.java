package com.alpharip.staffmod.prototypes.blockitemuse;

public final class UseModule {
    private final UseSettings settings;
    private final UseRuleRegistry rules = new UseRuleRegistry();
    private final UseAuditLog audit;
    private final UseService service;
    private final UseEventBridge bridge;
    private final UseProfileManager profiles = new UseProfileManager();
    private final UseProfileService profileService = new UseProfileService(profiles, rules);
    private final UseStore store = new InMemoryUseStore();
    private final UsePersistenceService persistence = new UsePersistenceService(store);

    public UseModule(UseSettings settings, UsePermission permission) {
        this.settings = settings == null ? UseDefaults.settings() : settings;
        UsePermission effectivePermission = permission == null
                ? new DenyByDefaultUsePermission() : permission;
        audit = new InMemoryUseAuditLog(this.settings.getLimit());
        service = new UseService(this.settings,
                new UseEvaluator(rules, new UseRuleMatcher()),
                effectivePermission, audit, new UseRateLimiter(this.settings.getCooldown()));
        bridge = new UseEventBridge(new UseEventAdapter(), service);
    }

    public UseRuleRegistry getRules() { return rules; }
    public UseAuditLog getAudit() { return audit; }
    public UseService getService() { return service; }
    public UseEventBridge getBridge() { return bridge; }
    public UseProfileManager getProfiles() { return profiles; }
    public UseProfileService getProfileService() { return profileService; }
    public UsePersistenceService getPersistence() { return persistence; }

    public UseSnapshot snapshot() {
        return new UseSnapshot(settings, rules.ordered(), audit.snapshot());
    }
}
