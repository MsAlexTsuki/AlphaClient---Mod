package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Original finite-value collector, extended with opt-in descriptive consistency analysis. */
public class MovementConsistencyScore {
    private final List<Double> values = new ArrayList<Double>();

    public void addValue(double value) {
        if (!Double.isNaN(value) && !Double.isInfinite(value)) { values.add(value); }
    }
    public int getCount() { return values.size(); }
    public List<Double> getValues() {
        return Collections.unmodifiableList(new ArrayList<Double>(values));
    }
    public double getMean() {
        if (values.isEmpty()) { return 0.0D; }
        double total = 0.0D;
        for (Double value : values) { total += value; }
        return total / values.size();
    }
    public void clear() { values.clear(); }

    /** Creates an immutable copy of the current values. */
    public MovementConsistencySnapshot createSnapshot() {
        return new MovementConsistencySnapshot(getValues());
    }

    /** Runs descriptive analysis without changing the original collection. */
    public MovementConsistencyAnalysisResult analyze() {
        return new MovementConsistencyAnalysisService().analyze(createSnapshot());
    }
}
