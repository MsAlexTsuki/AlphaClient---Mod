package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

import com.alpharip.staffmod.staffops.ideas.FlyAnalyzer;
import java.util.List;

/** Computes descriptive metrics while preserving the snapshot's insertion-order semantics. */
public final class FlyAnalysisEngine {
    public FlyAnalysisResult analyze(FlyObservationSnapshot snapshot, FlyAnalysisSettings settings) {
        FlyValidation validation = new FlyValidator().validate(snapshot, settings);
        if (!validation.isValid()) return new FlyAnalysisResult(validation, null);

        List<FlyAnalyzer.Observation> observations = snapshot.getObservations();
        int grounded = 0;
        int finite = 0;
        int nonFinite = 0;
        int descendingPairs = 0;
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        double sum = 0.0d;
        long previousTimestamp = 0L;
        boolean hasPrevious = false;

        for (FlyAnalyzer.Observation observation : observations) {
            if (observation.isOnGround()) grounded++;
            double delta = observation.getVerticalDelta();
            if (Double.isNaN(delta) || Double.isInfinite(delta)) {
                nonFinite++;
            } else {
                finite++;
                min = Math.min(min, delta);
                max = Math.max(max, delta);
                sum += delta;
            }
            if (hasPrevious && observation.getTimestampMillis() < previousTimestamp) {
                descendingPairs++;
            }
            previousTimestamp = observation.getTimestampMillis();
            hasPrevious = true;
        }

        double mean = finite == 0 ? Double.NaN : sum / finite;
        if (finite == 0) {
            min = Double.NaN;
            max = Double.NaN;
        }
        FlyMovementStatistics statistics = new FlyMovementStatistics(
                observations.size(), grounded, observations.size() - grounded,
                finite, nonFinite, min, max, mean, descendingPairs);
        return new FlyAnalysisResult(validation, statistics);
    }
}
