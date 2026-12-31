package com.alpharip.staffmod.attacktimingmod;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronized process-local snapshot storage; nothing is written to disk. */
public final class InMemoryAttackTimingRepository implements AttackTimingRepository {
    private final List<AttackTimingSnapshot> snapshots = new ArrayList<AttackTimingSnapshot>();

    @Override
    public synchronized void save(AttackTimingSnapshot snapshot, int limit) {
        if (snapshot == null) throw new IllegalArgumentException("Snapshot is required.");
        snapshots.add(snapshot);
        trim(limit);
    }

    @Override
    public synchronized AttackTimingSnapshot getLatest() {
        return snapshots.isEmpty() ? null : snapshots.get(snapshots.size() - 1);
    }

    @Override
    public synchronized List<AttackTimingSnapshot> getRecent() {
        return Collections.unmodifiableList(new ArrayList<AttackTimingSnapshot>(snapshots));
    }

    @Override
    public synchronized void trim(int limit) {
        if (limit < 1) throw new IllegalArgumentException("Limit must be positive.");
        while (snapshots.size() > limit) snapshots.remove(0);
    }

    @Override
    public synchronized void clear() { snapshots.clear(); }
}
