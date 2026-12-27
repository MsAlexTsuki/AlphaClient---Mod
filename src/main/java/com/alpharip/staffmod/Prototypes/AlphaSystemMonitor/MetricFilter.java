package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MetricFilter {
    public List<MetricValue> onlyAvailable(List<MetricValue> values) {
        if (values == null) return Collections.emptyList();
        List<MetricValue> result = new ArrayList<MetricValue>();
        for (MetricValue value : values) if (value != null) result.add(value);
        return Collections.unmodifiableList(result);
    }
}
