package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable defensive copy of timing samples in their original order. */
public final class InteractionTimingSnapshot {
    private final List<Long> samples;

    public InteractionTimingSnapshot(List<Long> samples) {
        this.samples = samples == null ? Collections.<Long>emptyList()
                : Collections.unmodifiableList(new ArrayList<Long>(samples));
    }

    public List<Long> getSamples() { return samples; }
    public int size() { return samples.size(); }
}
