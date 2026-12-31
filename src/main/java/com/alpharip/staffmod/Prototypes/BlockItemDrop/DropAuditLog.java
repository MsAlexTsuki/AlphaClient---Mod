package com.alpharip.staffmod.prototypes.blockitemdrop;
public interface DropAuditLog {
    void append(DropAuditEntry e);
    java.util.List<DropAuditEntry> snapshot();
    void clear();
}
