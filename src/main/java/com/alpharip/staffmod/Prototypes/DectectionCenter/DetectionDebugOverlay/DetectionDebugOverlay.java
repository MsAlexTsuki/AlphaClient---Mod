package com.alpharip.staffmod.detectioncenter.debugoverlay;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Stores debug overlay values for a future UI. */
public class DetectionDebugOverlay {
    private final List<String> entries = new ArrayList<String>();
    public void add(String value) {
        if (value != null && !value.trim().isEmpty()) { entries.add(value.trim()); }
    }
    public List<String> snapshot() {
        return Collections.unmodifiableList(new ArrayList<String>(entries));
    }
    public void clear() { entries.clear(); }
}