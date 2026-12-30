package com.alpharip.staffmod.Prototypes.AimAnalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Selects the newest N samples from an already ordered sequence. */
public final class AimWindow {
    private AimWindow() { }
    public static List<AimSample> latest(List<AimSample> samples, int limit) {
        if (samples == null || limit < 1) return Collections.emptyList();
        int start = Math.max(0, samples.size() - limit);
        return Collections.unmodifiableList(new ArrayList<AimSample>(samples.subList(start, samples.size())));
    }
}