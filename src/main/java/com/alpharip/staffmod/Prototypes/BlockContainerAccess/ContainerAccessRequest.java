package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessRequest {
    private final String id, requester, container, reason;
    private final ContainerAccessAction action;
    private final long created;
    public ContainerAccessRequest(String id, String requester, String container, ContainerAccessAction action, String reason, long created) {
        this.id=c(id);
        this.requester=c(requester);
        this.container=c(container);
        this.action=action;
        this.reason=reason==null?"":reason.trim();
        this.created=created;
    }
    private static String c(String s) {
        return s==null?"":s.trim();
    }
    public String getId() {
        return id;
    }
    public String getRequester() {
        return requester;
    }
    public String getContainer() {
        return container;
    }
    public ContainerAccessAction getAction() {
        return action;
    }
    public String getReason() {
        return reason;
    }
    public long getCreated() {
        return created;
    }
}
