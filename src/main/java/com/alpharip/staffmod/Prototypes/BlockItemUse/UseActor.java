package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseActor {
    private final String id, name;
    private final java.util.Set<String> groups;
    private final UseGameMode mode;
    public UseActor(String i, String n, java.util.Set<String> g, UseGameMode m) {
        if(i==null||i.trim().isEmpty())throw new IllegalArgumentException("actor id");
        id=i;
        name=n==null?i:n;
        groups=java.util.Collections.unmodifiableSet(new java.util.HashSet<String>(g==null?java.util.Collections.<String>emptySet():g));
        mode=m==null?UseGameMode.UNKNOWN:m;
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
    public UseGameMode getMode() {
        return mode;
    }
}
