package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessRule {
    private final String id, message;
    private final int priority;
    private final boolean enabled, ownerOnly;
    private final ContainerAccessDecision decision;
    private final Set<ContainerAccessAction>actions;
    private final Set<String>players, groups, roles, types, worlds, regions;
    private final Set<Integer>dimensions;
    ContainerAccessRule(String id, int priority, boolean enabled, boolean ownerOnly, ContainerAccessDecision decision, String message, Set<ContainerAccessAction>a, Set<String>p, Set<String>g, Set<String>r, Set<String>t, Set<String>w, Set<Integer>d, Set<String>z) {
        this.id=id;
        this.priority=priority;
        this.enabled=enabled;
        this.ownerOnly=ownerOnly;
        this.decision=decision;
        this.message=message;
        actions=cp(a);
        players=cp(p);
        groups=cp(g);
        roles=cp(r);
        types=cp(t);
        worlds=cp(w);
        dimensions=cp(d);
        regions=cp(z);
    }
    private static <T>Set<T>cp(Set<T>s) {
        return Collections.unmodifiableSet(new LinkedHashSet<T>(s==null?Collections.<T>emptySet():s));
    }
    public String getId() {
        return id;
    }
    public int getPriority() {
        return priority;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public boolean isOwnerOnly() {
        return ownerOnly;
    }
    public ContainerAccessDecision getDecision() {
        return decision;
    }
    public String getMessage() {
        return message;
    }
    public Set<ContainerAccessAction>getActions() {
        return actions;
    }
    public Set<String>getPlayers() {
        return players;
    }
    public Set<String>getGroups() {
        return groups;
    }
    public Set<String>getRoles() {
        return roles;
    }
    public Set<String>getTypes() {
        return types;
    }
    public Set<String>getWorlds() {
        return worlds;
    }
    public Set<Integer>getDimensions() {
        return dimensions;
    }
    public Set<String>getRegions() {
        return regions;
    }
}
