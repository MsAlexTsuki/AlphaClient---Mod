package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time inventory interaction history. */
public final class InventoryInteractionSnapshot {
    private final List<InventoryInteractionAnalyzer.Action> actions;

    public InventoryInteractionSnapshot(List<InventoryInteractionAnalyzer.Action> actions) {
        this.actions = actions == null
                ? Collections.<InventoryInteractionAnalyzer.Action>emptyList()
                : Collections.unmodifiableList(new ArrayList<InventoryInteractionAnalyzer.Action>(actions));
    }
    public List<InventoryInteractionAnalyzer.Action> getActions() { return actions; }
    public int size() { return actions.size(); }
    public boolean isEmpty() { return actions.isEmpty(); }
}
