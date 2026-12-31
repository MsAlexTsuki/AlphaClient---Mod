package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRequestService {
    private final DropPermission permission;
    private final java.util.Map<String, DropRequest> pending=new java.util.LinkedHashMap<String, DropRequest>();
    public DropRequestService(DropPermission p) {
        permission=p;
    }
    public synchronized boolean submit(DropRequest r) {
        if(r==null||r.getId()==null||pending.containsKey(r.getId()))return false;
        pending.put(r.getId(), r);
        return true;
    }
    public synchronized boolean remove(String reviewer, String id) {
        return permission.canManage(reviewer)&&pending.remove(id)!=null;
    }
    public synchronized java.util.List<DropRequest> pending() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<DropRequest>(pending.values()));
    }
}
