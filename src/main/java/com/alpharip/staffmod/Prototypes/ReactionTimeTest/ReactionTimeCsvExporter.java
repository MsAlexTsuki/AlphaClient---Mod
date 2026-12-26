package com.alpharip.staffmod.prototypes.reactiontimetest;

import java.util.List;

/** Exports completed in-memory sessions as CSV text; writing the file is left to the caller. */
public final class ReactionTimeCsvExporter {
    public String export(ReactionTimeResult result) {
        if (result == null) throw new IllegalArgumentException("result must not be null");
        StringBuilder csv = new StringBuilder("trial,reaction_ms,false_start,completed_at_epoch_ms\n");
        for (ReactionTimeTrial trial : result.getTrials()) {
            csv.append(trial.getNumber()).append(',')
                    .append(trial.getReactionMillis() < 0L ? "" : Long.toString(trial.getReactionMillis())).append(',')
                    .append(trial.isFalseStart()).append(',')
                    .append(trial.getCompletedAtMillis()).append('\n');
        }
        csv.append("\nmetric,value\n")
                .append("average_ms,").append(result.getAverageMillis()).append('\n')
                .append("median_ms,").append(result.getMedianMillis()).append('\n')
                .append("best_ms,").append(result.getBestMillis()).append('\n')
                .append("false_starts,").append(result.getFalseStarts()).append('\n')
                .append("duration_ms,").append(result.getDurationMillis()).append('\n');
        return csv.toString();
    }
}
