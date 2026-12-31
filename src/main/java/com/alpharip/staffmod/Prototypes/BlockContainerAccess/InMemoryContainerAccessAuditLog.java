package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class InMemoryContainerAccessAuditLog implements ContainerAccessAuditLog {
    private final List<ContainerAccessAuditEntry>entries=new ArrayList<ContainerAccessAuditEntry>();
    public synchronized void append(ContainerAccessAuditEntry e, int max) {
        if(e==null)return;
        entries.add(e);
        while(entries.size()>Math.max(1, max))entries.remove(0);
    }
    public synchronized List<ContainerAccessAuditEntry>snapshot() {
        return Collections.unmodifiableList(new ArrayList<ContainerAccessAuditEntry>(entries));
    }
    public synchronized void clear() {
        entries.clear();
    }
}
