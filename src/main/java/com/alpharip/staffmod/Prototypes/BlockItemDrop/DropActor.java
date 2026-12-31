package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropActor {
    private final String id, name;
    private final java.util.Set<String> groups;
    private final DropGameMode gameMode;
    public DropActor(String id, String name, java.util.Set<String> groups, DropGameMode mode) {
        if(blank(id))throw new IllegalArgumentException("actor id");
        this.id=id;
        this.name=name==null?id:name;
        this.groups=java.util.Collections.unmodifiableSet(new java.util.HashSet<String>(groups==null?java.util.Collections.<String>emptySet():groups));
        gameMode=mode==null?DropGameMode.UNKNOWN:mode;
    }
    private static boolean blank(String s) {
        return s==null||s.trim().isEmpty();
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
    public DropGameMode getGameMode() {
        return gameMode;
    }
}
