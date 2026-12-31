package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionActor {
    private final String id, name;
    private final java.util.Set<String> groups;
    public InteractionActor(String id, String name, java.util.Set<String> groups) {
        if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("actor id");
        this.id=id;
        this.name=name==null?id:name;
        this.groups=java.util.Collections.unmodifiableSet(new java.util.HashSet<String>(groups==null?java.util.Collections.<String>emptySet():groups));
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public java.util.Set<String> getGroups() {
        return groups;
    }
}
