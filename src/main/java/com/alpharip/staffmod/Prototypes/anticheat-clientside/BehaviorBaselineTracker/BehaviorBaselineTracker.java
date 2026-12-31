package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker.BehaviorBaselineService;
import java.util.List;

/**
 * Compatibility facade for the original caller-driven behavior observation collector.
 * Values are supplied by the caller; this class does not observe Minecraft gameplay.
 */
public class BehaviorBaselineTracker {
    private final BehaviorBaselineService service = new BehaviorBaselineService();

    public void record(String playerId, String metric, double value) {
        service.record(playerId, metric, value);
    }

    public List<Double> getObservations(String playerId, String metric) {
        return service.getObservations(playerId, metric);
    }

    public void clear() {
        service.clear();
    }

    /** Additional prototype API; does not change the original three-method contract. */
    public com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker.BehaviorBaselineSnapshot snapshot() {
        return service.snapshot();
    }
}
