package com.alpharip.staffmod.Prototypes.CallWheel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Calculates evenly spaced positions without depending on a GUI toolkit. */
public final class CallWheelLayout {
    public Map<String, CallWheelPoint> calculate(List<Callout> callouts, double radius, double startAngleDegrees) {
        if (callouts == null || Double.isNaN(radius) || Double.isInfinite(radius) || radius <= 0.0D)
            throw new IllegalArgumentException("Callouts and positive finite radius required");
        Map<String, CallWheelPoint> positions = new LinkedHashMap<String, CallWheelPoint>();
        List<Callout> enabled = new ArrayList<Callout>();
        for (Callout callout : callouts) if (callout != null && callout.isEnabled()) enabled.add(callout);
        if (enabled.isEmpty()) return Collections.unmodifiableMap(positions);
        double step = 360.0D / enabled.size();
        for (int i = 0; i < enabled.size(); i++) {
            double angle = Math.toRadians(startAngleDegrees + step * i - 90.0D);
            positions.put(enabled.get(i).getId(),
                    new CallWheelPoint(Math.cos(angle) * radius, Math.sin(angle) * radius, startAngleDegrees + step * i));
        }
        return Collections.unmodifiableMap(positions);
    }
}