package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Calculates descriptive statistics; it does not classify behavior as legitimate or cheating. */
public final class BehaviorBaselineCalculator {
    public BehaviorBaselineStatistics calculate(List<Double> values) {
        if (values == null || values.isEmpty()) return null;
        List<Double> sorted = new ArrayList<Double>();
        double sum = 0.0;
        for (Double boxed : values) {
            if (boxed == null || Double.isNaN(boxed.doubleValue()) || Double.isInfinite(boxed.doubleValue())) continue;
            sorted.add(boxed);
            sum += boxed.doubleValue();
        }
        if (sorted.isEmpty()) return null;
        Collections.sort(sorted);
        int n=sorted.size();
        double mean=sum/n, squared=0.0;
        for (Double value : sorted) { double delta=value.doubleValue()-mean; squared += delta*delta; }
        double median = n%2==1 ? sorted.get(n/2).doubleValue()
                : (sorted.get(n/2-1).doubleValue()+sorted.get(n/2).doubleValue())/2.0;
        return new BehaviorBaselineStatistics(n, sorted.get(0), sorted.get(n-1), mean, median, Math.sqrt(squared/n));
    }
}
