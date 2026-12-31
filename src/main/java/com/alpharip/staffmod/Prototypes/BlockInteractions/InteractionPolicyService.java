package com.alpharip.staffmod.prototypes.blockinteractions;

/** Coordinates activation of a stored interaction profile. */
public final class InteractionPolicyService {
    private final InteractionProfileManager profiles;
    private final InteractionProfileApplier applier = new InteractionProfileApplier();
    private final InteractionRuleRegistry rules;

    public InteractionPolicyService(
            InteractionProfileManager profiles,
            InteractionRuleRegistry rules) {
        if (profiles == null || rules == null) {
            throw new IllegalArgumentException("Profile manager and rule registry are required.");
        }
        this.profiles = profiles;
        this.rules = rules;
    }

    public boolean activate(String id) {
        InteractionProfile profile = profiles.get(id);
        if (profile == null) {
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
