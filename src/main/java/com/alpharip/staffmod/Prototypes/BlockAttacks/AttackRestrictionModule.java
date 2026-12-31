package com.alpharip.staffmod.Prototypes.BlockAttacks;
/** Composition root for the complete standalone CoreGuard attack-restriction prototype. */
public final class AttackRestrictionModule {
    private final AttackRestrictionService service;
    private final AttackRestrictionProfileManager profiles=new AttackRestrictionProfileManager();
    private final AttackRestrictionPersistenceService persistence;
    private final AttackRestrictionReportFormatter reports=new AttackRestrictionReportFormatter();
    public AttackRestrictionModule() {
        service=new AttackRestrictionService();
        persistence=new AttackRestrictionPersistenceService(new InMemoryAttackRestrictionStore());
    }
    public AttackRestrictionService service() {
        return service;
    }
    public AttackRestrictionProfileManager profiles() {
        return profiles;
    }
    public AttackRestrictionPersistenceService persistence() {
        return persistence;
    }
    public AttackRestrictionReportFormatter reports() {
        return reports;
    }
    public AttackRestrictionAdminService admin(AttackPermission p) {
        return new AttackRestrictionAdminService(service, p);
    }
}
