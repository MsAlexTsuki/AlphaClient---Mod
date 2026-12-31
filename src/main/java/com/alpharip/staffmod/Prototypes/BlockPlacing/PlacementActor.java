package com.alpharip.staffmod.prototypes.blockplacing;
/** Actor identity and externally resolved group metadata. */
public final class PlacementActor  {
    
     private final String id,name,mode;
     private final java.util.Set<String> groups;
    
     public PlacementActor(String id,String name,String mode,java.util.Set<String> groups) {
        if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("id");
        this.id=id.trim();
        this.name=name==null?"":name;
        this.mode=mode==null?"":mode;
        this.groups=groups==null?java.util.Collections.<String>emptySet():java.util.Collections.unmodifiableSet(new java.util.HashSet<String>(groups));

    }
    
     public String getId() {
        return id;

    }
     public String getName() {
        return name;

    }
     public String getMode() {
        return mode;

    }
     public java.util.Set<String> getGroups() {
        return groups;

    }
    

}
