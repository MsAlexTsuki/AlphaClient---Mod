package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessSubject {
    private final String id, name;
    private final Set<String>groups, roles;
    public ContainerAccessSubject(String id, String name, Set<String>groups, Set<String>roles) {
        this.id=c(id);
        this.name=c(name);
        this.groups=copy(groups);
        this.roles=copy(roles);
    }
    private static String c(String s) {
        return s==null?"":s.trim();
    }
    private static Set<String>copy(Set<String>s) {
        Set<String>r=new LinkedHashSet<String>();
        if(s!=null)for(String v:s)if(v!=null&&!v.trim().isEmpty())r.add(v.trim());
        return Collections.unmodifiableSet(r);
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Set<String>getGroups() {
        return groups;
    }
    public Set<String>getRoles() {
        return roles;
    }
}
