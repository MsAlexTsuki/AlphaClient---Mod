package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable point-in-time record collection. */
public final class BanSnapshot {
    private final List<BanRecord> records; private final long capturedAtMillis;
    public BanSnapshot(List<BanRecord> records,long capturedAtMillis){this.records=Collections.unmodifiableList(new ArrayList<BanRecord>(records));this.capturedAtMillis=capturedAtMillis;}
    public List<BanRecord> getRecords(){return records;} public long getCapturedAtMillis(){return capturedAtMillis;}
}
