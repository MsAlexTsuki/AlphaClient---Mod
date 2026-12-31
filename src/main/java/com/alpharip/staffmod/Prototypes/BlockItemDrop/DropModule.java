package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.List;

/** Composition root for item-drop rules, event adaptation, management and persistence. */
public final class DropModule {
    private DropSettings settings;
    private final DropPermission permission;
    private final DropRuleRegistry rules = new DropRuleRegistry();
    private final InMemoryDropAuditLog audit;
    private final DropService service;
    private final DropEventBridge bridge;
    private final DropAdminService admin;
    private final DropAuditQueryService auditQuery;
    private final DropManagementFacade management;
    private final DropRequestService requests;
    private final DropProfileManager profiles = new DropProfileManager();
    private final DropProfileService profileService;
    private final DropPersistenceService persistence;

    public DropModule(DropSettings settings, DropPermission permission) {
        this(settings, permission, new InMemoryDropStore());
    }

    public DropModule(
            DropSettings settings,
            DropPermission permission,
            DropStore store) {
        if (settings == null || permission == null || store == null) {
            throw new IllegalArgumentException("Drop module dependencies are required.");
        }

        this.settings = settings;
        this.permission = permission;
        audit = new InMemoryDropAuditLog(settings.getHistoryLimit());
        service = new DropService(
                settings,
                new DropEvaluator(rules, new DropRuleMatcher()),
                permission,
                audit,
                new DropRateLimiter(settings.getCooldownMillis()));
        bridge = new DropEventBridge(new DropEventAdapter(), service);
        admin = new DropAdminService(permission, rules);
        auditQuery = new DropAuditQueryService(audit);
        management = new DropManagementFacade(admin, auditQuery);
        requests = new DropRequestService(permission);
        profileService = new DropProfileService(profiles, rules);
        persistence = new DropPersistenceService(store);
    }

    public DropRuleRegistry getRules() {
        return rules;
    }

    public InMemoryDropAuditLog getAudit() {
        return audit;
    }

    public DropService getService() {
        return service;
    }

    public DropEventBridge getBridge() {
        return bridge;
    }

    public DropAdminService getAdmin() {
        return admin;
    }

    public DropManagementFacade getManagement() {
        return management;
    }

    public DropRequestService getRequests() {
        return requests;
    }

    public DropProfileManager getProfiles() {
        return profiles;
    }

    public DropProfileService getProfileService() {
        return profileService;
    }

    public DropPersistenceService getPersistence() {
        return persistence;
    }

    public DropSnapshot snapshot() {
        return new DropSnapshot(settings, rules.ordered(), audit.snapshot());
    }

    public boolean activateProfile(String actor, String profileId) {
        return permission.canManage(actor) && profileService.activate(profileId);
    }

    public synchronized boolean restore(DropSnapshot snapshot) {
        if (snapshot == null || snapshot.getSettings() == null
                || snapshot.getRules() == null || snapshot.getAudit() == null) {
            return false;
        }

        DropRuleRegistry candidate = new DropRuleRegistry();
        DropRuleValidation validation = candidate.replaceAll(snapshot.getRules());
        if (!validation.isValid()) {
            return false;
        }
        for (DropAuditEntry entry : snapshot.getAudit()) {
            if (entry == null) {
                return false;
            }
        }

        DropRuleValidation applied = rules.replaceAll(candidate.ordered());
        if (!applied.isValid()) {
            return false;
        }

        settings = snapshot.getSettings();
        service.updateSettings(settings);
        audit.setLimit(settings.getHistoryLimit());
        audit.clear();
        List<DropAuditEntry> entries = snapshot.getAudit();
        for (int index = entries.size() - 1; index >= 0; index--) {
            audit.append(entries.get(index));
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
