package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable ordered observations for one player/metric pair. */
public final class BehaviorMetricSeries {
    private final String playerId;
    private final String metric;
    private final List<BehaviorObservation> observations;
    public BehaviorMetricSeries(String playerId, String metric, List<BehaviorObservation> observations) {
        this.playerId = playerId;
        this.metric = metric;
        this.observations = Collections.unmodifiableList(new ArrayList<BehaviorObservation>(observations));
    }
    public String getPlayerId() {
        return playerId;
    }
    public String getMetric() {
        return metric;
    }
    public List<BehaviorObservation> getObservations() {
        return observations;
    }
    public int size() {
        return observations.size();
    }
}
