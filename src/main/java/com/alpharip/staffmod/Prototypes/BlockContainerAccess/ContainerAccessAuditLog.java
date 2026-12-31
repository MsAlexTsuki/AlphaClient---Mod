package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.List;
public interface ContainerAccessAuditLog {
    void append(ContainerAccessAuditEntry entry, int max);
    List<ContainerAccessAuditEntry>snapshot();
    void clear();
}
