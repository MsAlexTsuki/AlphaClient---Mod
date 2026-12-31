package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessHistoryQuery {
    private final String actor, container;
    private final ContainerAccessAction action;
    private final ContainerAccessDecision decision;
    private final long from, to;
    public ContainerAccessHistoryQuery(String actor, String container, ContainerAccessAction action, ContainerAccessDecision decision, long from, long to) {
        this.actor=c(actor);
        this.container=c(container);
        this.action=action;
        this.decision=decision;
        this.from=from;
        this.to=to;
    }
    private static String c(String s) {
        return s==null?"":s.trim();
    }
    public List<ContainerAccessAuditEntry>apply(List<ContainerAccessAuditEntry>in) {
        List<ContainerAccessAuditEntry>out=new ArrayList<ContainerAccessAuditEntry>();
        if(in!=null)for(ContainerAccessAuditEntry e:in)if((actor.isEmpty()||actor.equals(e.getActor()))&&(container.isEmpty()||container.equals(e.getContainer()))&&(action==null||action==e.getAction())&&(decision==null||decision==e.getDecision())&&(from<=0||e.getTimestamp()>=from)&&(to<=0||e.getTimestamp()<=to))out.add(e);
        return Collections.unmodifiableList(out);
    }
}
