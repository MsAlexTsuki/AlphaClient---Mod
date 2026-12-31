package com.alpharip.staffmod.prototypes.blockitemuse;

public final class UseProfileService {
    private final UseProfileManager profiles;
    private final UseProfileApplier applier;
    private final UseRuleRegistry rules;

    public UseProfileService(UseProfileManager profiles, UseRuleRegistry rules) {
        if (profiles == null || rules == null) {
            throw new IllegalArgumentException("Profile manager and rule registry are required.");
        }
        this.profiles = profiles;
        this.rules = rules;
        this.applier = new UseProfileApplier();
    }

    public boolean activate(String id) {
        UseProfile profile = profiles.get(id);
        return profile != null && applier.apply(profile, rules).isValid();
    }
}
