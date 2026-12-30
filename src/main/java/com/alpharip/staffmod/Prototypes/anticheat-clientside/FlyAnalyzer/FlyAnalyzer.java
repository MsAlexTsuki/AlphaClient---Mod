package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer.FlyAnalysisResult;
import com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer.FlyAnalysisService;
import com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer.FlyObservationSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Records supplied flight-related observations for review; it does not detect or flag players. */
public final class FlyAnalyzer {
    /** Immutable observation record. Values are retained exactly as supplied. */
    public static final class Observation {
        private final long timestampMillis;
        private final double verticalDelta;
        private final boolean onGround;

        public Observation(long timestampMillis, double verticalDelta, boolean onGround) {
            this.timestampMillis = timestampMillis;
            this.verticalDelta = verticalDelta;
            this.onGround = onGround;
        }
        public long getTimestampMillis() { return timestampMillis; }
        public double getVerticalDelta() { return verticalDelta; }
        public boolean isOnGround() { return onGround; }
    }

    private final List<Observation> observations = new ArrayList<Observation>();

    public synchronized void add(Observation observation) {
        if (observation != null) observations.add(observation);
    }

    public synchronized List<Observation> getObservations() {
        return Collections.unmodifiableList(new ArrayList<Observation>(observations));
    }

    public synchronized void clear() { observations.clear(); }

    /** Creates an immutable copy for analysis without changing the recorded observations. */
    public synchronized FlyObservationSnapshot snapshot() {
        return new FlyObservationSnapshot(observations);
    }

    /** Runs descriptive analysis on a point-in-time copy of the observations. */
    public synchronized FlyAnalysisResult analyze() {
        return new FlyAnalysisService().analyze(snapshot());
    }
}
