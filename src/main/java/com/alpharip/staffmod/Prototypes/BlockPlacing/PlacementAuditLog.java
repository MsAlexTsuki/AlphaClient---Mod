package com.alpharip.staffmod.prototypes.blockplacing;
public interface PlacementAuditLog  {
    void append(PlacementAuditEntry entry);
    java.util.List<PlacementAuditEntry> snapshot();

}
