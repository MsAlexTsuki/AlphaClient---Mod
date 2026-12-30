package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer.GroundMovementAnalysisResult;
import com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer.GroundMovementAnalysisService;
import com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer.GroundMovementSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Foundational data model for GroundMovementAnalyzer; callers provide observations explicitly. */
public class GroundMovementAnalyzer {
    private final List<Double> observations = new ArrayList<Double>();

    public synchronized void addObservation(double value) {
        if (!Double.isNaN(value) && !Double.isInfinite(value)) {
            observations.add(value);
        }
    }

    public synchronized List<Double> getObservations() {
        return Collections.unmodifiableList(new ArrayList<Double>(observations));
    }

    public synchronized int getObservationCount() {
        return observations.size();
    }

    public synchronized double getAverage() {
        if (observations.isEmpty()) { return 0.0D; }
        double total = 0.0D;
        for (Double value : observations) { total += value; }
        return total / observations.size();
    }

    public synchronized void clear() {
        observations.clear();
    }

    /** Returns an immutable point-in-time copy without changing recorded observations. */
    public synchronized GroundMovementSnapshot snapshot() {
        return new GroundMovementSnapshot(observations);
    }

    /** Runs optional descriptive analysis over a point-in-time copy. */
    public synchronized GroundMovementAnalysisResult analyze() {
        return new GroundMovementAnalysisService().analyze(snapshot());
    }
}
