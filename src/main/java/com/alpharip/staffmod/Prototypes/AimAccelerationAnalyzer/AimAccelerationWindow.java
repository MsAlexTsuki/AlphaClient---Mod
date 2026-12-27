package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AimAccelerationWindow {
    private AimAccelerationWindow() { }
    public static List<AimAccelerationSample> latest(List<AimAccelerationSample> input, int count) {
        if (input == null || count < 1 || input.isEmpty()) { return Collections.emptyList(); }
        int start = Math.max(0, input.size() - count);
        return Collections.unmodifiableList(new ArrayList<AimAccelerationSample>(input.subList(start, input.size())));
    }
}
