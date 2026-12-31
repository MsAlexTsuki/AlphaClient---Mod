package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Applies a complete profile through the registry's atomic validation path. */
public final class DropProfileApplier {
    public void apply(DropProfile profile, DropRuleRegistry registry) {
        if (profile == null || registry == null) {
            throw new IllegalArgumentException("Profile and rule registry are required.");
        }
        DropRuleValidation validation = registry.replaceAll(profile.getRules());
        if (!validation.isValid()) {
            throw new IllegalArgumentException(
                    "Profile contains invalid drop rules: " + validation.getErrors());
        }
    }
}
