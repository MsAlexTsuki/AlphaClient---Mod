package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PhishingWarningHistory {
    private final int capacity;
    private final List<PhishingWarning> warnings = new ArrayList<PhishingWarning>();

    public PhishingWarningHistory(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
    }

    public synchronized void add(PhishingWarning warning) {
        if (warning == null) throw new IllegalArgumentException("warning is required");
        warnings.add(warning);
        while (warnings.size() > capacity) warnings.remove(0);
    }

    public synchronized List<PhishingWarning> snapshot() {
        return Collections.unmodifiableList(new ArrayList<PhishingWarning>(warnings));
    }

    public synchronized void clear() { warnings.clear(); }
    public int getCapacity() { return capacity; }
}
