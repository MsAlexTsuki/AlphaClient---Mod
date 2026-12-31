package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Standalone prototype facade. Preserves the original idea's enabled flag and
 * lightweight string-record API while the structured workflow lives beside it.
 */
public final class SeniorCoachingBoard {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public synchronized void addRecord(String record) {
        if (record != null && !record.trim().isEmpty()) records.add(record.trim());
    }

    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public synchronized void clearRecords() { records.clear(); }
}
