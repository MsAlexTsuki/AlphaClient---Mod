package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessProfile {
    private final String id, description;
    private final List<ContainerAccessRule>rules;
    public ContainerAccessProfile(String id, String description, List<ContainerAccessRule>rules) {
        this.id=id==null?"":id.trim();
        this.description=description==null?"":description.trim();
        this.rules=Collections.unmodifiableList(new ArrayList<ContainerAccessRule>(rules==null?Collections.<ContainerAccessRule>emptyList():rules));
    }
    public String getId() {
        return id;
    }
    public String getDescription() {
        return description;
    }
    public List<ContainerAccessRule>getRules() {
        return rules;
    }
}
