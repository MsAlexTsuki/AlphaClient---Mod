package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AssistHistory {
    private final int maximumRecords;
    private final List<AssistRecord> records = new ArrayList<AssistRecord>();

    public AssistHistory(int maximumRecords) { this.maximumRecords = maximumRecords; }

    public synchronized void addAll(List<AssistRecord> additions) {
        if (additions == null) return;
        for (AssistRecord record : additions) {
            records.add(record);
            while (records.size() > maximumRecords) records.remove(0);
        }
    }

    public synchronized List<AssistRecord> snapshot() {
        return Collections.unmodifiableList(new ArrayList<AssistRecord>(records));
    }

    public synchronized void clear() { records.clear(); }
    public synchronized int size() { return records.size(); }
}
