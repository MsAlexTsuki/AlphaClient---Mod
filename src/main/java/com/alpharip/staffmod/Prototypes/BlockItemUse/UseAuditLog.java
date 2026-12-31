package com.alpharip.staffmod.prototypes.blockitemuse;
public interface UseAuditLog {
    void append(UseAuditEntry e);
    java.util.List<UseAuditEntry> snapshot();
    void clear();
}
