package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of one key and its ordered signal labels. */
public final class DetectionCorrelationGroup {
    private final String key;
    private final List<String> signals;

    public DetectionCorrelationGroup(String key, List<String> signals) {
        this.key = key;
        this.signals = Collections.unmodifiableList(new ArrayList<String>(signals));
    }

    public String getKey() { return key; }
    public List<String> getSignals() { return signals; }
    public int getSignalCount() { return signals.size(); }
}
