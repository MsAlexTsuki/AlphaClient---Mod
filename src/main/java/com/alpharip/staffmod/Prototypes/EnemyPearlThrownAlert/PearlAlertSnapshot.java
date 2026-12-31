package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

import java.util.List;

public final class PearlAlertSnapshot {
    private final boolean enabled;
    private final List<PearlThrowRecord> records;
    public PearlAlertSnapshot(boolean enabled, List<PearlThrowRecord> records) {
        this.enabled=enabled; this.records=records;
    }
    public boolean isEnabled(){return enabled;}
    public List<PearlThrowRecord> getRecords(){return records;}
    public int getCount(){return records == null ? 0 : records.size();}
}
