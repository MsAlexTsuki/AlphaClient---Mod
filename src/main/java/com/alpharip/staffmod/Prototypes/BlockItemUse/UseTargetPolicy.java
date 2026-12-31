package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseTargetPolicy {
    public boolean matches(UseTarget t, UseTargetType type, String id) {
        return t!=null&&(type==null||type==t.getType())&&(id==null||id.equals(t.getId()));
    }
}
