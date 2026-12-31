package com.alpharip.staffmod.prototypes.blockinteractions;

/** Applies a profile only when every contained rule validates. */
public final class InteractionProfileApplier {
    public void apply(InteractionProfile profile, InteractionRuleRegistry registry) {
        if (profile == null || registry == null) {
            throw new IllegalArgumentException("Profile and rule registry are required.");
        }

        InteractionRuleValidation validation = registry.replaceAll(profile.getRules());
        if (!validation.isValid()) {
            throw new IllegalArgumentException(
                    "Profile contains invalid interaction rules: " + validation.getErrors());
        }
    }
}
