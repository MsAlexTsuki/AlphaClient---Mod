package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseProfile {
    private final String id, name;
    private final java.util.List<UseRule> rules;
    public UseProfile(String i, String n, java.util.List<UseRule> r) {
        if(i==null||n==null||r==null)throw new IllegalArgumentException();
        id=i;
        name=n;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<UseRule>(r));
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public java.util.List<UseRule> getRules() {
        return rules;
    }
}
