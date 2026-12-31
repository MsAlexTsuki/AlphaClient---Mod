package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores caller-supplied event references in insertion order.
 * The collector does not interpret or correlate the contents of a reference.
 */
public class DetectionEventCorrelator {
    private final List<String> entries = new ArrayList<String>();

    public synchronized boolean add(String value) {
        if (value == null) {
            return false;
        }
        entries.add(value);
        return true;
    }

    public synchronized List<String> snapshot() {
        return Collections.unmodifiableList(new ArrayList<String>(entries));
    }

    public synchronized void clear() {
        entries.clear();
    }

    /** Runs descriptive analysis on a defensive snapshot. */
    public DetectionEventCorrelationResult analyze(DetectionEventCorrelationSettings settings) {
        return new DetectionEventCorrelationAnalyzer().analyze(snapshot(), settings);
    }
}
