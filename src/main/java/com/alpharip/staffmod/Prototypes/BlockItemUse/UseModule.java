package com.alpharip.staffmod.prototypes.blockitemuse;

/** Composition root for item-use policy, audit, event adaptation and local persistence. */
public final class UseModule {
    private UseSettings settings;
    private final UseRuleRegistry rules = new UseRuleRegistry();
    private final UseAuditLog audit;
    private final UsePermission permission;
    private final UseService service;
    private final UseEventBridge bridge;
    private final UseProfileManager profiles = new UseProfileManager();
    private final UseProfileService profileService;
    private final UseStore store = new InMemoryUseStore();
    private final UsePersistenceService persistence =
            new UsePersistenceService(store);

    public UseModule(UseSettings settings, UsePermission permission) {
        this.settings = settings == null ? UseDefaults.settings() : settings;
        UsePermission effectivePermission = permission == null
                ? new DenyByDefaultUsePermission()
                : permission;

        this.permission = effectivePermission;
        audit = new InMemoryUseAuditLog(this.settings.getLimit());
        service = new UseService(
                this.settings,
                new UseEvaluator(rules, new UseRuleMatcher()),
                effectivePermission,
                audit,
                new UseRateLimiter(this.settings.getCooldown()));
        bridge = new UseEventBridge(new UseEventAdapter(), service);
        profileService = new UseProfileService(profiles, rules, effectivePermission);
    }

    public UseRuleRegistry getRules() {
        return rules;
    }

    public UseAuditLog getAudit() {
        return audit;
    }

    public UseService getService() {
        return service;
    }

    public UseEventBridge getBridge() {
        return bridge;
    }

    public UseProfileManager getProfiles() {
        return profiles;
    }

    public UseProfileService getProfileService() {
        return profileService;
    }

    public UsePersistenceService getPersistence() {
        return persistence;
    }

    public UseSettings getSettings() {
        return settings;
    }

    public UsePermission getPermission() {
        return permission;
    }

    public synchronized UseSnapshot snapshot() {
        return new UseSnapshot(settings, rules.ordered(), audit.snapshot());
    }

    public synchronized boolean restore(UseSnapshot snapshot) {
        if (snapshot == null || snapshot.getSettings() == null
                || snapshot.getRules() == null || snapshot.getAudit() == null) {
            return false;
        }

        UseRuleRegistry candidate = new UseRuleRegistry();
        UseRuleValidation validation = candidate.replaceAll(snapshot.getRules());
        if (!validation.isValid()) {
            return false;
        }
        for (UseAuditEntry entry : snapshot.getAudit()) {
            if (entry == null) {
                return false;
            }
        }

        UseRuleValidation applied = rules.replaceAll(candidate.ordered());
        if (!applied.isValid()) {
            return false;
        }

        settings = snapshot.getSettings();
        service.updateSettings(settings);
        if (audit instanceof InMemoryUseAuditLog) {
            ((InMemoryUseAuditLog) audit).setLimit(settings.getLimit());
        }
        audit.clear();
        // The audit log inserts newest entries at the front; restore oldest first.
        for (int index = snapshot.getAudit().size() - 1; index >= 0; index--) {
            audit.append(snapshot.getAudit().get(index));
        }
        return true;
    }

    public void save() {
        persistence.save(this);
    }

    public boolean load() {
        return persistence.restore(this);
    }
}
