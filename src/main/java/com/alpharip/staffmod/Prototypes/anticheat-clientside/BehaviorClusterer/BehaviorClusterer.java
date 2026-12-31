package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.Prototypes.BehaviorClusterer.BehaviorClusterService;
import java.util.List;

/** Compatibility facade preserving the original caller-defined behavior grouping API. */
public class BehaviorClusterer {
    private final BehaviorClusterService service = new BehaviorClusterService();

    public boolean add(String clusterName, String label) {
        return service.add(clusterName, label);
    }

    public List<String> getBehaviors(String clusterName) {
        return service.getBehaviors(clusterName);
    }

    public void clear() {
        service.clear();
    }

    /** Additional prototype API for immutable inspection. */
    public com.alpharip.staffmod.Prototypes.BehaviorClusterer.BehaviorClusterSnapshot snapshot() {
        return service.snapshot();
    }
}
