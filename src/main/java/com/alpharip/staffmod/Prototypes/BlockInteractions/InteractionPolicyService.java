package com.alpharip.staffmod.prototypes.blockinteractions;

/** Permission-gated activation of a stored interaction profile. */
public final class InteractionPolicyService {
    private final InteractionProfileManager profiles;
    private final InteractionProfileApplier applier = new InteractionProfileApplier();
    private final InteractionRuleRegistry rules;
    private final InteractionPermission permission;

    public InteractionPolicyService(
            InteractionProfileManager profiles,
            InteractionRuleRegistry rules,
            InteractionPermission permission) {
        if (profiles == null || rules == null || permission == null) {
            throw new IllegalArgumentException("Profile, rule and permission dependencies are required.");
        }
        this.profiles = profiles;
        this.rules = rules;
        this.permission = permission;
    }

    public boolean activate(String actorId, String profileId) {
        if (actorId == null || actorId.trim().isEmpty()
                || !permission.canManage(actorId)) {
            return false;
        }

        InteractionProfile profile = profiles.get(profileId);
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
