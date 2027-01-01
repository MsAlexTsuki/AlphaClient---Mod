package com.alpharip.staffmod.Prototypes.CallWheel;

/** Immutable visible/hidden and current-selection state. */
public final class CallWheelState {
    private final boolean open;
    private final String selectedCalloutId;
    private final int selectedIndex;
    public CallWheelState(boolean open, String selectedCalloutId, int selectedIndex) {
        this.open = open; this.selectedCalloutId = selectedCalloutId; this.selectedIndex = selectedIndex;
    }
    public boolean isOpen() { return open; }
    public String getSelectedCalloutId() { return selectedCalloutId; }
    public int getSelectedIndex() { return selectedIndex; }
}