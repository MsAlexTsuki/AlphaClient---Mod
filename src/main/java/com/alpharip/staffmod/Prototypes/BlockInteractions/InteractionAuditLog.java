package com.alpharip.staffmod.prototypes.blockinteractions;
public interface InteractionAuditLog {
    void append(InteractionAuditEntry e);
    java.util.List<InteractionAuditEntry> snapshot();
    void clear();
}
