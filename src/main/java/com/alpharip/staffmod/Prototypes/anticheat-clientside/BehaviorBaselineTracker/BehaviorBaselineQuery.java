package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;
/** Optional exact-match filters for immutable baseline snapshots. Null means no filter. */
public final class BehaviorBaselineQuery {
    private final String playerId, metric;
    public BehaviorBaselineQuery(String playerId, String metric) {
        this.playerId=playerId;
        this.metric=metric;
    }
    public String getPlayerId() {
        return playerId;
    }
    public String getMetric() {
        return metric;
    }
    public boolean matches(BehaviorMetricSeries series) {
        return series != null && (playerId == null || playerId.equals(series.getPlayerId()))
        && (metric == null || metric.equals(series.getMetric()));
    }
}
