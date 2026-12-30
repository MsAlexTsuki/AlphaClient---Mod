package com.alpharip.staffmod.staffops.ideas;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Calculates descriptive summaries while retaining source event order. */
public final class InteractionAnalysisEngine {
    public InteractionStatistics analyze(InteractionSnapshot snapshot) {
        List<InteractionAnalyzer.Interaction> events = snapshot.getInteractions();
        Map<String, Integer> actors = new LinkedHashMap<String, Integer>();
        Map<String, Integer> targets = new LinkedHashMap<String, Integer>();
        Map<String, Integer> kinds = new LinkedHashMap<String, Integer>();
        int blankActors = 0;
        int blankTargets = 0;
        int blankKinds = 0;
        int regressions = 0;
        boolean hasPrevious = false;
        long previous = 0L;
        boolean hasRange = false;
        long earliest = 0L;
        long latest = 0L;

        for (InteractionAnalyzer.Interaction event : events) {
            if (event == null) continue;
            String actor = event.getActor();
            String target = event.getTarget();
            String kind = event.getKind();
            if (actor.length() == 0) blankActors++;
            increment(actors, actor);
            if (target.length() == 0) blankTargets++;
            increment(targets, target);
            if (kind.length() == 0) blankKinds++;
            increment(kinds, kind);

            long timestamp = event.getTimestampMillis();
            if (!hasRange) {
                earliest = timestamp;
                latest = timestamp;
                hasRange = true;
            } else {
                if (timestamp < earliest) earliest = timestamp;
                if (timestamp > latest) latest = timestamp;
            }
            if (hasPrevious && timestamp < previous) regressions++;
            previous = timestamp;
            hasPrevious = true;
        }

        return new InteractionStatistics(events.size(), blankActors, blankTargets,
                blankKinds, regressions, hasRange, earliest, latest,
                actors, targets, kinds);
    }

    private static void increment(Map<String, Integer> counts, String key) {
        Integer current = counts.get(key);
        counts.put(key, current == null ? 1 : current + 1);
    }
}
