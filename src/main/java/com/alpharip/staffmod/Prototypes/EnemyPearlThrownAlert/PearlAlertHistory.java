package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PearlAlertHistory {
    private final int limit;
    private final List<PearlThrowRecord> records = new ArrayList<PearlThrowRecord>();
    public PearlAlertHistory(int limit) { this.limit = Math.max(1, limit); }
    public synchronized void add(PearlThrowRecord record) {
        if (record == null) return;
        records.add(0, record);
        while (records.size() > limit) records.remove(records.size()-1);
    }
    public synchronized List<PearlThrowRecord> snapshot() {
        return Collections.unmodifiableList(new ArrayList<PearlThrowRecord>(records));
    }
    public synchronized int size() { return records.size(); }
    public synchronized void clear() { records.clear(); }
}
