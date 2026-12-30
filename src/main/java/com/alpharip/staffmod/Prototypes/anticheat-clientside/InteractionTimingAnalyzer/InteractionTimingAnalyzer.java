package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Stores non-negative caller-supplied timing samples for later descriptive review. */
public class InteractionTimingAnalyzer {
    private final List<Long> samples = new ArrayList<Long>();

    public synchronized void record(long sample) {
        if (sample >= 0L) { samples.add(sample); }
    }

    public synchronized int getCount() { return samples.size(); }

    public synchronized List<Long> getSamples() {
        return Collections.unmodifiableList(new ArrayList<Long>(samples));
    }

    public synchronized double getAverage() {
        if (samples.isEmpty()) { return 0.0D; }
        double sum = 0.0D;
        for (Long sample : samples) { sum += sample; }
        return sum / samples.size();
    }

    public synchronized void clear() { samples.clear(); }

    /** Creates an immutable point-in-time view for analysis. */
    public synchronized InteractionTimingSnapshot snapshot() {
        return new InteractionTimingSnapshot(samples);
    }

    /** Runs the default descriptive analysis without changing stored samples. */
    public synchronized InteractionTimingAnalysisResult analyze() {
        return new InteractionTimingAnalysisService().analyze(snapshot());
    }
}
