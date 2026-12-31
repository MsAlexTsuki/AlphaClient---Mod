package com.alpharip.staffmod.Prototypes.BlockAttacks;

/** Named immutable collection of attack restriction rules. */
public final class AttackRestrictionProfile {
    private final String id;
    private final String name;
    private final AttackRestrictionRuleSet rules;

    public AttackRestrictionProfile(String id, String name, AttackRestrictionRuleSet rules) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Profile ID is required");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Profile name is required");
        }
        if (rules == null) {
            throw new IllegalArgumentException("Profile rule set is required");
        }

        this.id = id;
        this.name = name;
        this.rules = rules;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public AttackRestrictionRuleSet getRules() {
        return rules;
    }
}
