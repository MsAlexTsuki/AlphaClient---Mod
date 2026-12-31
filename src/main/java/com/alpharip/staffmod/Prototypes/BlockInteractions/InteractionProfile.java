package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionProfile {
    private final String id, name;
    private final java.util.List<InteractionRule> rules;
    public InteractionProfile(String id, String name, java.util.List<InteractionRule> rules) {
        if(id==null||name==null)throw new IllegalArgumentException();
        this.id=id;
        this.name=name;
        this.rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<InteractionRule>(rules));
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public java.util.List<InteractionRule> getRules() {
        return rules;
    }
}
