package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseRequestService {
    private final UsePermission permission;
    private final java.util.Map<String, UseRequest> pending=new java.util.LinkedHashMap<String, UseRequest>();
    public UseRequestService(UsePermission p) {
        permission=p;
    }
    public synchronized boolean submit(UseRequest r) {
        if(r==null||r.getId()==null||pending.containsKey(r.getId()))return false;
        pending.put(r.getId(), r);
        return true;
    }
    public synchronized boolean remove(String reviewer, String id) {
        return permission.canManage(reviewer)&&pending.remove(id)!=null;
    }
    public synchronized java.util.List<UseRequest> pending() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<UseRequest>(pending.values()));
    }
}
