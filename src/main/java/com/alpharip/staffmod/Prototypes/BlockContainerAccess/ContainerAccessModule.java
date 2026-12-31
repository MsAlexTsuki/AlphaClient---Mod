package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessModule {
    private final ContainerAccessRuleRegistry rules=new ContainerAccessRuleRegistry();
    private final ContainerAccessRegionRegistry regions=new ContainerAccessRegionRegistry();
    private final ContainerAccessProfileManager profiles=new ContainerAccessProfileManager();
    private final ContainerAccessRequestService requests;
    private final ContainerAccessStore store=new InMemoryContainerAccessStore();
    private final ContainerAccessPersistenceService persistence=new ContainerAccessPersistenceService(store);
    private final ContainerAccessPermission permission;
    private final ContainerAccessService service;
    private final ContainerAccessAdminService admin;
    private final ContainerAccessReportFormatter formatter=new ContainerAccessReportFormatter();
    public ContainerAccessModule(ContainerAccessPermission p) {
        permission=p==null?new DenyByDefaultContainerAccessPermission():p;
        requests=new ContainerAccessRequestService(permission);
        service=new ContainerAccessService(ContainerAccessPolicy.defaults(), rules, permission, new InMemoryContainerAccessAuditLog());
        admin=new ContainerAccessAdminService(permission, rules);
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
        return new ContainerAccessDiagnostics(service.getPolicy(), rules.size(), service.getAudit().size(), regions.all().size());
    }
    public String report() {
        return formatter.format(service.getPolicy(), rules.ordered(), service.getAudit());
    }
    public void save() {
        persistence.save(service.snapshot());
    }
    public void load() {
        service.restore(persistence.load());
    }
}
