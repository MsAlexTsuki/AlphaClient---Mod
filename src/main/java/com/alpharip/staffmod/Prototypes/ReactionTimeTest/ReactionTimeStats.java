package com.alpharip.staffmod.prototypes.reactiontimetest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Aggregated, in-memory statistics across completed sessions. */
public final class ReactionTimeStats {
    private final List<ReactionTimeResult> history = new ArrayList<ReactionTimeResult>();

    public synchronized void add(ReactionTimeResult result, int maximumEntries) {
        if (result == null) throw new IllegalArgumentException("result must not be null");
        if (maximumEntries < 1) throw new IllegalArgumentException("maximumEntries must be positive");
        history.add(result);
        while (history.size() > maximumEntries) history.remove(0);
    }

    public synchronized List<ReactionTimeResult> getHistory() {
        return Collections.unmodifiableList(new ArrayList<ReactionTimeResult>(history));
    }

    public synchronized int getCompletedSessions() { return history.size(); }

    public synchronized long getAllTimeBestMillis() {
        long best = -1L;
        for (ReactionTimeResult result : history) {
            if (result.getBestMillis() >= 0L && (best < 0L || result.getBestMillis() < best))
                best = result.getBestMillis();
        }
        return best;
    }

    public synchronized void clear() { history.clear(); }
}
