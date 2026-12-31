package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleSet {
    private final String id;
    private final java.util.List<DropRule> rules;
    public DropRuleSet(String id, java.util.List<DropRule> rs) {
        this.id=id;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<DropRule>(rs));
    }
    public String getId() {
        return id;
    }
    public java.util.List<DropRule> getRules() {
        return rules;
    }
}
