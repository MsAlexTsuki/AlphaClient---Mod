package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropProfile {
    private final String id, name;
    private final java.util.List<DropRule> rules;
    public DropProfile(String id, String name, java.util.List<DropRule> rs) {
        if(id==null||name==null)throw new IllegalArgumentException();
        this.id=id;
        this.name=name;
        rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<DropRule>(rs));
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public java.util.List<DropRule> getRules() {
        return rules;
    }
}
