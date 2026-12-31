package com.alpharip.staffmod.Prototypes.BlockAttacks;
public final class AttackRestrictionProfile {
    private final String id, name;
    private final AttackRestrictionRuleSet rules;
    public AttackRestrictionProfile(String id, String name, AttackRestrictionRuleSet r) {
        this.id=id;
        this.name=name;
        rules=r;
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
