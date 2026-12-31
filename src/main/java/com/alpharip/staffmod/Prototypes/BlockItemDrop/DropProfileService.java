package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Validates and activates named rule profiles. */
public final class DropProfileService {
    private final DropProfileManager profiles;
    private final DropRuleRegistry rules;
    private final DropProfileValidator validator = new DropProfileValidator();
    private final DropProfileApplier applier = new DropProfileApplier();

    public DropProfileService(DropProfileManager profiles, DropRuleRegistry rules) {
        if (profiles == null || rules == null) {
            throw new IllegalArgumentException("Profile manager and rule registry are required.");
        }
        this.profiles = profiles;
        this.rules = rules;
    }

    public boolean activate(String id) {
        DropProfile profile = profiles.get(id);
        if (profile == null || !validator.validate(profile).isEmpty()) {
            return false;
        }
        try {
            applier.apply(profile, rules);
            return true;
        } catch (IllegalArgumentException invalidProfile) {
            return false;
        }
    }
}
