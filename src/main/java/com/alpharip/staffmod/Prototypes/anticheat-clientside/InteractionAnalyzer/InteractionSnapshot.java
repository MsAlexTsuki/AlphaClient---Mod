package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time interaction collection. */
public final class InteractionSnapshot {
    private final List<InteractionAnalyzer.Interaction> interactions;

    public InteractionSnapshot(List<InteractionAnalyzer.Interaction> interactions) {
        this.interactions = interactions == null
                ? Collections.<InteractionAnalyzer.Interaction>emptyList()
                : Collections.unmodifiableList(
                        new ArrayList<InteractionAnalyzer.Interaction>(interactions));
    }

    public List<InteractionAnalyzer.Interaction> getInteractions() {
        return interactions;
    }

    public int size() {
        return interactions.size();
    }
}
