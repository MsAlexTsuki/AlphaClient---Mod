package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessSnapshot {
    private final ContainerAccessPolicy policy;
    private final List<ContainerAccessRule>rules;
    private final List<ContainerAccessAuditEntry>audit;
    private final long next;
    public ContainerAccessSnapshot(ContainerAccessPolicy p, List<ContainerAccessRule>r, List<ContainerAccessAuditEntry>a, long n) {
        policy=p;
        rules=Collections.unmodifiableList(new ArrayList<ContainerAccessRule>(r));
        audit=Collections.unmodifiableList(new ArrayList<ContainerAccessAuditEntry>(a));
        next=n;
    }
    public ContainerAccessPolicy getPolicy() {
        return policy;
    }
    public List<ContainerAccessRule>getRules() {
        return rules;
    }
    public List<ContainerAccessAuditEntry>getAudit() {
        return audit;
    }
    public long getNext() {
        return next;
    }
}
