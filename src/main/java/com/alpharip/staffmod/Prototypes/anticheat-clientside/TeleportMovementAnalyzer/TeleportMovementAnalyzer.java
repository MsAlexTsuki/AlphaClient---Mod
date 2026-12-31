package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Foundational finite-number observation store for teleport movement analysis.
 * Values are supplied by callers; this class does not collect Minecraft events.
 */
public class TeleportMovementAnalyzer {
    private final List<Double> values = new ArrayList<Double>();

    public void record(double value) {
        if (!Double.isNaN(value) && !Double.isInfinite(value)) {
            values.add(value);
        }
    }

    public int size() {
        return values.size();
    }

    public List<Double> snapshot() {
        return Collections.unmodifiableList(new ArrayList<Double>(values));
    }

    public double mean() {
        if (values.isEmpty()) {
            return 0.0D;
        }
        double sum = 0.0D;
        for (Double value : values) {
            sum += value;
        }
        return sum / values.size();
    }

    public void reset() {
        values.clear();
    }

    /** Creates an immutable view for the separate, bounded analysis pipeline. */
    public TeleportMovementSnapshot createSnapshot() {
        return new TeleportMovementSnapshot(snapshot());
    }

    /** Runs descriptive analysis without changing the legacy collector API. */
    public TeleportMovementResult analyze(TeleportMovementSettings settings) {
        return new TeleportMovementAnalysisService().analyze(createSnapshot(), settings);
    }
}
