package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable presentation snapshot for a future Minecraft GUI adapter. */
public final class CalcSnapshot {
    private final boolean enabled; private final List<CalcHistoryEntry> history;
    public CalcSnapshot(boolean enabled, List<CalcHistoryEntry> history) {
        if (history == null) throw new IllegalArgumentException("History is required.");
        this.enabled = enabled;
        this.history = Collections.unmodifiableList(new ArrayList<CalcHistoryEntry>(history));
    }
    public boolean isEnabled() { return enabled; }
    public List<CalcHistoryEntry> getHistory() { return history; }
}