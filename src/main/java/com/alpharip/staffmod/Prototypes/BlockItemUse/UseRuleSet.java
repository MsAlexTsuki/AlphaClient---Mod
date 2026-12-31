package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseRuleSet {
    private final String id;
    private final java.util.List<UseRule> rules;
    public UseRuleSet(String i, java.util.List<UseRule> r) {
        id=i;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<UseRule>(r));
    }
    public String getId() {
        return id;
    }
    public java.util.List<UseRule> getRules() {
        return rules;
    }
}
