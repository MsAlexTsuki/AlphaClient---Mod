package com.alpharip.staffmod.Prototypes.CallWheel;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Read-only view model for a GUI renderer. */
public final class CallWheelSnapshot {
    private final CallWheelState state;
    private final List<Callout> callouts;
    private final Map<String, CallWheelPoint> positions;
    public CallWheelSnapshot(CallWheelState state, List<Callout> callouts, Map<String, CallWheelPoint> positions) {
        this.state = state;
        this.callouts = Collections.unmodifiableList(new java.util.ArrayList<Callout>(callouts));
        this.positions = Collections.unmodifiableMap(new LinkedHashMap<String, CallWheelPoint>(positions));
    }
    public CallWheelState getState() { return state; }
    public List<Callout> getCallouts() { return callouts; }
    public Map<String, CallWheelPoint> getPositions() { return positions; }
}