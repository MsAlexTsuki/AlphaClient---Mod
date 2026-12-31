package com.alpharip.staffmod.prototypes.blockitemuse;

public final class UseProfileApplier {
    public UseRuleValidation apply(UseProfile profile, UseRuleRegistry registry) {
        if (profile == null || registry == null) {
            return new UseRuleValidation(
                    java.util.Collections.singletonList("Profile and rule registry are required."));
        }
        java.util.List<String> errors = new UseProfileValidator().validate(profile);
        if (!errors.isEmpty()) return new UseRuleValidation(errors);
        return registry.replaceAll(profile.getRules());
    }
}
