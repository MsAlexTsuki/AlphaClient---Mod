package com.alpharip.staffmod.absorptiontimer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AbsorptionTimerSnapshot {
    private final AbsorptionTimerSettings settings;
    private final List<AbsorptionTimerView> timers;
    private final List<AbsorptionTimerRecord> history;

    public AbsorptionTimerSnapshot(AbsorptionTimerSettings settings,
            List<AbsorptionTimerView> timers, List<AbsorptionTimerRecord> history) {
        this.settings = settings;
        this.timers = Collections.unmodifiableList(
            new ArrayList<AbsorptionTimerView>(timers));
        this.history = Collections.unmodifiableList(
            new ArrayList<AbsorptionTimerRecord>(history));
    }

    public AbsorptionTimerSettings getSettings() { return settings; }
    public List<AbsorptionTimerView> getTimers() { return timers; }
    public List<AbsorptionTimerRecord> getHistory() { return history; }
}