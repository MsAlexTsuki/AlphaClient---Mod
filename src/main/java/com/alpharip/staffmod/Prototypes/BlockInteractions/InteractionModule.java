package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.Collections;
import java.util.List;

/** Composition root for the standalone interaction restriction prototype. */
public final class InteractionModule {
    private final InteractionRuleRegistry rules = new InteractionRuleRegistry();
    private final InteractionPermission permission;
    private final InMemoryInteractionAuditLog audit;
    private final InteractionService service;
    private final InteractionEventBridge bridge;
    private final InteractionProfileManager profiles = new InteractionProfileManager();
    private final InteractionPolicyService policy;
    private final InteractionRequestService requests;
    private final InteractionAdminService admin;
    private final InteractionAuditQueryService query;
    private final InteractionManagementFacade management;
    private final InteractionStore store = new InMemoryInteractionStore();
    private final InteractionPersistenceService persistence =
            new InteractionPersistenceService(store);
    private InteractionSettings settings;

    public InteractionModule(InteractionSettings settings, InteractionPermission permission) {
        this.settings = settings == null ? InteractionSettings.defaults() : settings;
        this.permission = permission == null
                ? new DenyByDefaultInteractionPermission()
                : permission;
        audit = new InMemoryInteractionAuditLog(this.settings.getHistoryLimit());
        service = new InteractionService(
                this.settings,
                new InteractionEvaluator(rules, new InteractionRuleMatcher()),
                this.permission,
                audit,
                new InteractionRateLimiter(this.settings.getCooldownMillis()));
        bridge = new InteractionEventBridge(new InteractionEventAdapter(), service);
        policy = new InteractionPolicyService(profiles, rules);
        requests = new InteractionRequestService(this.permission);
        admin = new InteractionAdminService(this.permission, rules);
        query = new InteractionAuditQueryService(audit);
        management = new InteractionManagementFacade(admin, query);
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

    public InteractionSettings getSettings() {
        return settings;
    }

    public InteractionProfileManager getProfiles() {
        return profiles;
    }

    public InteractionPolicyService getPolicy() {
        return policy;
    }

    public InteractionRequestService getRequests() {
        return requests;
    }

    public InteractionAdminService getAdmin() {
        return admin;
    }

    public InteractionManagementFacade getManagement() {
        return management;
    }

    public InteractionPersistenceService getPersistence() {
        return persistence;
    }

    public InteractionSnapshot snapshot() {
        return new InteractionSnapshot(settings, rules.ordered(), audit.snapshot());
    }

    public boolean activateProfile(String actor, String profileId) {
        return permission.canManage(actor) && policy.activate(profileId);
    }

    public boolean restore(InteractionSnapshot snapshot) {
        if (snapshot == null || snapshot.getSettings() == null
                || snapshot.getRules() == null || snapshot.getAudit() == null) {
            return false;
        }

        InteractionRuleRegistry candidate = new InteractionRuleRegistry();
        InteractionRuleValidation validation = candidate.replaceAll(snapshot.getRules());
        if (!validation.isValid()) {
            return false;
        }
        for (InteractionAuditEntry entry : snapshot.getAudit()) {
            if (entry == null) {
                return false;
            }
        }

        InteractionRuleValidation applied = rules.replaceAll(candidate.ordered());
        if (!applied.isValid()) {
            return false;
        }

        settings = snapshot.getSettings();
        service.updateSettings(settings);
        audit.setLimit(settings.getHistoryLimit());
        audit.clear();

        // The log inserts newest entries at the front, so restore oldest first.
        List<InteractionAuditEntry> entries = snapshot.getAudit();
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
