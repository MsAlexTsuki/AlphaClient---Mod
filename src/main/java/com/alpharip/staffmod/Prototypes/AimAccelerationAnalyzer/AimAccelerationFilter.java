package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AimAccelerationFilter {
    private AimAccelerationFilter() { }
    public static List<AimAccelerationSample> apply(List<AimAccelerationSample> samples, AimAccelerationQuery query) {
        if (samples == null || query == null) { return Collections.emptyList(); }
        List<AimAccelerationSample> result = new ArrayList<AimAccelerationSample>();
        for (AimAccelerationSample sample : samples) {
            if (sample.getTimestamp() < query.getFromInclusive() || sample.getTimestamp() > query.getToInclusive()) { continue; }
            if (query.getSourceId() != null && !query.getSourceId().equals(sample.getSourceId())) { continue; }
            result.add(sample);
        }
        return Collections.unmodifiableList(result);
    }
}
