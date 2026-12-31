package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for the original scalar aim-acceleration observation API. */
public class AimAccelerationAnalyzer {
    private final List<Double> values = new ArrayList<Double>();

    public void record(double value) {
        if (!Double.isNaN(value) && !Double.isInfinite(value)) {
            values.add(value);
        }
    }

    public int size() { return values.size(); }

    public List<Double> snapshot() {
        return Collections.unmodifiableList(new ArrayList<Double>(values));
    }

    public double mean() {
        if (values.isEmpty()) { return 0.0D; }
        double sum = 0.0D;
        for (Double value : values) { sum += value.doubleValue(); }
        return sum / values.size();
    }

    public void reset() { values.clear(); }
}
