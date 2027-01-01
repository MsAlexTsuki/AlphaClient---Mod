package com.alpharip.staffmod.Prototypes.CallWheel;

import java.util.List;

/** Maintains open state and validates index selection against enabled entries. */
public final class CallWheelSelectionController {
    private boolean open;
    private String selectedId;
    private int selectedIndex = -1;
    public synchronized void open() { open = true; selectedId = null; selectedIndex = -1; }
    public synchronized void close() { open = false; selectedId = null; selectedIndex = -1; }
    public synchronized boolean select(int index, List<Callout> enabled) {
        if (!open || enabled == null || index < 0 || index >= enabled.size()) return false;
        Callout callout = enabled.get(index);
        if (callout == null || !callout.isEnabled()) return false;
        selectedId = callout.getId(); selectedIndex = index; return true;
    }
    public synchronized CallWheelState snapshot() { return new CallWheelState(open, selectedId, selectedIndex); }
}