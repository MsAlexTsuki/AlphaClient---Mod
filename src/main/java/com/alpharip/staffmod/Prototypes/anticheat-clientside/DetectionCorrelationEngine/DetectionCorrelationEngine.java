package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Groups caller-supplied signal labels by a shared correlation key.
 * This class does not infer relationships between different keys.
 */
public class DetectionCorrelationEngine {
    private final Map<String, List<String>> signalsByKey =
            new LinkedHashMap<String, List<String>>();

    public synchronized boolean addSignal(String correlationKey, String signal) {
        String key = normalize(correlationKey);
        String value = normalize(signal);
        if (key == null || value == null) {
            return false;
        }
        List<String> signals = signalsByKey.get(key);
        if (signals == null) {
            signals = new ArrayList<String>();
            signalsByKey.put(key, signals);
        }
        signals.add(value);
        return true;
    }

    public synchronized List<String> getSignals(String correlationKey) {
        String key = normalize(correlationKey);
        List<String> signals = key == null ? null : signalsByKey.get(key);
        return signals == null ? Collections.<String>emptyList()
                : Collections.unmodifiableList(new ArrayList<String>(signals));
    }

    public synchronized void clearKey(String correlationKey) {
        String key = normalize(correlationKey);
        if (key != null) {
            signalsByKey.remove(key);
        }
    }

    /** Returns an immutable, insertion-ordered defensive snapshot. */
    public synchronized Map<String, List<String>> snapshot() {
        Map<String, List<String>> copy = new LinkedHashMap<String, List<String>>();
        for (Map.Entry<String, List<String>> entry : signalsByKey.entrySet()) {
            copy.put(entry.getKey(), Collections.unmodifiableList(
                    new ArrayList<String>(entry.getValue())));
        }
        return Collections.unmodifiableMap(copy);
    }

    /** Analyzes the current snapshot without modifying collected signals. */
    public DetectionCorrelationResult analyze(DetectionCorrelationSettings settings) {
        return new DetectionCorrelationAnalyzer().analyze(snapshot(), settings);
    }

    private String normalize(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
