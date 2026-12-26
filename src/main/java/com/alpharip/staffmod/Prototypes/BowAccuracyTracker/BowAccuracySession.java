package com.alpharip.staffmod.prototypes.bowaccuracytracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class BowAccuracySession {
    private final long startedAtMillis;
    private final List<BowShot> shots = new ArrayList<BowShot>();
    private boolean finished;
    private long finishedAtMillis;

    public BowAccuracySession(long startedAtMillis) {
        if (startedAtMillis < 0L) throw new IllegalArgumentException("startedAtMillis must not be negative");
        this.startedAtMillis = startedAtMillis;
    }

    public synchronized boolean record(BowShot shot, int maximumShots) {
        if (shot == null || finished || shots.size() >= maximumShots) return false;
        shots.add(shot);
        return true;
    }

    public synchronized boolean undoLast() {
        if (finished || shots.isEmpty()) return false;
        shots.remove(shots.size() - 1);
        return true;
    }

    public synchronized void clear() {
        if (!finished) shots.clear();
    }

    public synchronized void finish(long now) {
        if (!finished) {
            finished = true;
            finishedAtMillis = Math.max(startedAtMillis, now);
        }
    }

    public synchronized List<BowShot> getShots() {
        return Collections.unmodifiableList(new ArrayList<BowShot>(shots));
    }

    public synchronized boolean isFinished() { return finished; }
    public long getStartedAtMillis() { return startedAtMillis; }
    public synchronized long getEndedAtMillis(long now) {
        return finished ? finishedAtMillis : Math.max(startedAtMillis, now);
    }
}