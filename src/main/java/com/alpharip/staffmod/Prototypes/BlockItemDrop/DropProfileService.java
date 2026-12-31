package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Permission-gated validation and activation of named item-drop profiles. */
public final class DropProfileService {
    private final DropProfileManager profiles;
    private final DropRuleRegistry rules;
    private final DropPermission permission;
    private final DropProfileValidator validator = new DropProfileValidator();
    private final DropProfileApplier applier = new DropProfileApplier();

    public DropProfileService(
            DropProfileManager profiles,
            DropRuleRegistry rules,
            DropPermission permission) {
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

        DropProfile profile = profiles.get(profileId);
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
