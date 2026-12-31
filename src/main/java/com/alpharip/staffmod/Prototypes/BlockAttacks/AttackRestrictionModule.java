package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.Collections;

/** Composition root for the complete standalone CoreGuard attack-restriction prototype. */
public final class AttackRestrictionModule {
    private final AttackRestrictionService service;
    private final AttackRestrictionProfileManager profiles =
            new AttackRestrictionProfileManager();
    private final AttackRestrictionPersistenceService persistence;
    private final AttackRestrictionReportFormatter reports =
            new AttackRestrictionReportFormatter();

    public AttackRestrictionModule() {
        service = new AttackRestrictionService();
        persistence = new AttackRestrictionPersistenceService(
                new InMemoryAttackRestrictionStore());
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

    public AttackRestrictionAdminService admin(AttackPermission permissions) {
        return new AttackRestrictionAdminService(service, permissions);
    }

    public AttackRestrictionResult evaluate(AttackContext context, AttackPermission permissions) {
        return service.evaluate(context, permissions);
    }

    public AttackRuleValidation activateProfile(
            String actor,
            String profileId,
            AttackPermission permissions) {
        if (permissions == null || !permissions.mayManageRestrictions(actor)) {
            return new AttackRuleValidation(
                    Collections.singletonList("Permission denied."));
        }

        AttackRestrictionProfile profile = profiles.get(profileId);
        if (profile == null) {
            return new AttackRuleValidation(
                    Collections.singletonList("Profile not found: " + profileId));
        }

        return service.replaceRules(profile.getRules().getRules());
    }

    public void save() {
        persistence.save(service);
    }

    public boolean restore() {
        AttackRestrictionSnapshot stored = persistence.load();
        return stored != null && service.restore(stored);
    }
}
