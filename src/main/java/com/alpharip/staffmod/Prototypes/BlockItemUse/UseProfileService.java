package com.alpharip.staffmod.prototypes.blockitemuse;

/** Permission-gated validation and activation of named item-use profiles. */
public final class UseProfileService {
    private final UseProfileManager profiles;
    private final UseProfileApplier applier;
    private final UseRuleRegistry rules;
    private final UsePermission permission;

    public UseProfileService(
            UseProfileManager profiles,
            UseRuleRegistry rules,
            UsePermission permission) {
        if (profiles == null || rules == null || permission == null) {
            throw new IllegalArgumentException("Profile, rule and permission dependencies are required.");
        }
        this.profiles = profiles;
        this.rules = rules;
        this.permission = permission;
        this.applier = new UseProfileApplier();
    }

    public boolean activate(String actorId, String profileId) {
        if (actorId == null || actorId.trim().isEmpty()
                || !permission.canManage(actorId)) {
            return false;
        }

        UseProfile profile = profiles.get(profileId);
        return profile != null && applier.apply(profile, rules).isValid();
    }
}
