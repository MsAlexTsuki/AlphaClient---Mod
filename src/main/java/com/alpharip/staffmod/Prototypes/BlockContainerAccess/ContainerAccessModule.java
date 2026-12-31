package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.Collections;

/** Composition root for the standalone container-access policy prototype. */
public final class ContainerAccessModule {
    private final ContainerAccessRuleRegistry rules = new ContainerAccessRuleRegistry();
    private final ContainerAccessRegionRegistry regions = new ContainerAccessRegionRegistry();
    private final ContainerAccessProfileManager profiles = new ContainerAccessProfileManager();
    private final ContainerAccessRequestService requests;
    private final ContainerAccessStore store = new InMemoryContainerAccessStore();
    private final ContainerAccessPersistenceService persistence =
            new ContainerAccessPersistenceService(store);
    private final ContainerAccessPermission permission;
    private final ContainerAccessService service;
    private final ContainerAccessAdminService admin;
    private final ContainerAccessReportFormatter formatter =
            new ContainerAccessReportFormatter();

    public ContainerAccessModule(ContainerAccessPermission permission) {
        this.permission = permission == null
                ? new DenyByDefaultContainerAccessPermission()
                : permission;
        requests = new ContainerAccessRequestService(this.permission);
        service = new ContainerAccessService(
                ContainerAccessPolicy.defaults(),
                rules,
                this.permission,
                new InMemoryContainerAccessAuditLog());
        admin = new ContainerAccessAdminService(this.permission, rules);
    }

    public ContainerAccessService getService() {
        return service;
    }

    public ContainerAccessRuleRegistry getRules() {
        return rules;
    }

    public ContainerAccessRegionRegistry getRegions() {
        return regions;
    }

    public ContainerAccessProfileManager getProfiles() {
        return profiles;
    }

    public ContainerAccessRequestService getRequests() {
        return requests;
    }

    public ContainerAccessAdminService getAdmin() {
        return admin;
    }

    public ContainerAccessPersistenceService getPersistence() {
        return persistence;
    }

    public ContainerAccessDiagnostics diagnostics() {
        return new ContainerAccessDiagnostics(
                service.getPolicy(),
                rules.size(),
                service.getAudit().size(),
                regions.all().size());
    }

    public String report() {
        return formatter.format(service.getPolicy(), rules.ordered(), service.getAudit());
    }

    public ContainerAccessRuleValidation activateProfile(String actorId, String profileId) {
        if (actorId == null || actorId.trim().isEmpty()
                || !permission.canManage(actorId)) {
            return new ContainerAccessRuleValidation(
                    Collections.singletonList("Management permission denied."));
        }

        ContainerAccessProfile profile = profiles.get(profileId);
        if (profile == null) {
            return new ContainerAccessRuleValidation(
                    Collections.singletonList("Profile not found: " + profileId));
        }
        return rules.replaceAll(profile.getRules());
    }

    public void save() {
        persistence.save(service.snapshot());
    }

    /**
     * Loads the latest snapshot when one exists. A fresh in-memory store is a
     * normal empty state, not a malformed snapshot.
     */
    public void load() {
        tryLoad();
    }

    public boolean tryLoad() {
        ContainerAccessSnapshot snapshot = persistence.load();
        if (snapshot == null) {
            return false;
        }
        service.restore(snapshot);
        return true;
    }
}
