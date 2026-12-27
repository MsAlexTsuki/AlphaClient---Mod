package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AssistSession {
    private final long startedAt;
    private final List<AssistRecord> records = new ArrayList<AssistRecord>();
    private boolean finished;

    public AssistSession(long startedAt) { this.startedAt = startedAt; }

    public synchronized void addAll(List<AssistRecord> additions) {
        if (finished || additions == null) return;
        records.addAll(additions);
    }

    public synchronized void finish() { finished = true; }
    public synchronized boolean isFinished() { return finished; }
    public long getStartedAt() { return startedAt; }
    public synchronized List<AssistRecord> getRecords() {
        return Collections.unmodifiableList(new ArrayList<AssistRecord>(records));
    }
}
