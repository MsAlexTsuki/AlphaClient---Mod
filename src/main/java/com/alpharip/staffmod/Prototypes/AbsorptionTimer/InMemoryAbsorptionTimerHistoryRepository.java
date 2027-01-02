package com.alpharip.staffmod.absorptiontimer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class InMemoryAbsorptionTimerHistoryRepository
        implements AbsorptionTimerHistoryRepository {
    private final List<AbsorptionTimerRecord> records =
        new ArrayList<AbsorptionTimerRecord>();

    public synchronized void add(AbsorptionTimerRecord record, int capacity) {
        if (record == null || capacity <= 0) { return; }
        while (records.size() >= capacity) { records.remove(0); }
        records.add(record);
    }

    public synchronized List<AbsorptionTimerRecord> getAll() {
        return Collections.unmodifiableList(
            new ArrayList<AbsorptionTimerRecord>(records));
    }

    public synchronized void clear() { records.clear(); }
}