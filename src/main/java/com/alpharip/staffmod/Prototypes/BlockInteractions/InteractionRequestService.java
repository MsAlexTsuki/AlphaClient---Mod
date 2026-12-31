package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRequestService {
    private final InteractionPermission permission;
    private final java.util.Map<String, InteractionRequest> pending=new java.util.LinkedHashMap<String, InteractionRequest>();
    public InteractionRequestService(InteractionPermission p) {
        permission=p;
    }
    public synchronized boolean submit(InteractionRequest r) {
        if(r==null||r.getId()==null||pending.containsKey(r.getId()))return false;
        pending.put(r.getId(), r);
        return true;
    }
    public synchronized boolean remove(String reviewer, String id) {
        return permission.canManage(reviewer)&&pending.remove(id)!=null;
    }
    public synchronized java.util.List<InteractionRequest> pending() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<InteractionRequest>(pending.values()));
    }
}
