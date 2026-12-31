package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleSet {
    private final String id;
    private final java.util.List<InteractionRule> rules;
    public InteractionRuleSet(String id, java.util.List<InteractionRule> r) {
        this.id=id;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<InteractionRule>(r));
    }
    public String getId() {
        return id;
    }
    public java.util.List<InteractionRule> getRules() {
        return rules;
    }
}
