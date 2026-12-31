package com.alpharip.staffmod.prototypes.reactiontimetest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable summary of a completed practice session. */
public final class ReactionTimeResult {
    private final List<ReactionTimeTrial> trials;
    private final long averageMillis;
    private final long medianMillis;
    private final long bestMillis;
    private final int falseStarts;
    private final long durationMillis;

    public ReactionTimeResult(List<ReactionTimeTrial> trials, long durationMillis) {
        if (trials == null) throw new IllegalArgumentException("trials must not be null");
        List<ReactionTimeTrial> copy = new ArrayList<ReactionTimeTrial>(trials);
        this.trials = Collections.unmodifiableList(copy);
        List<Long> valid = new ArrayList<Long>();
        int early = 0;
        for (ReactionTimeTrial trial : copy) {
            if (trial.isFalseStart()) early++;
            else if (trial.hasValidReaction()) valid.add(trial.getReactionMillis());
        }
        Collections.sort(valid);
        this.falseStarts = early;
        this.bestMillis = valid.isEmpty() ? -1L : valid.get(0);
        if (valid.isEmpty()) {
            this.averageMillis = -1L;
            this.medianMillis = -1L;
        } else {
            long sum = 0L;
            for (Long value : valid) sum += value.longValue();
            this.averageMillis = sum / valid.size();
            int middle = valid.size() / 2;
            this.medianMillis = valid.size() % 2 == 0
                    ? (valid.get(middle - 1).longValue() + valid.get(middle).longValue()) / 2L
                    : valid.get(middle).longValue();
        }
        this.durationMillis = Math.max(0L, durationMillis);
    }

    public List<ReactionTimeTrial> getTrials() { return trials; }
    public int getAttemptCount() { return trials.size(); }
    public int getValidAttemptCount() { return trials.size() - falseStarts; }
    public int getFalseStarts() { return falseStarts; }
    public long getAverageMillis() { return averageMillis; }
    public long getMedianMillis() { return medianMillis; }
    public long getBestMillis() { return bestMillis; }
    public long getDurationMillis() { return durationMillis; }
    public boolean hasValidResults() { return averageMillis >= 0L; }
}
