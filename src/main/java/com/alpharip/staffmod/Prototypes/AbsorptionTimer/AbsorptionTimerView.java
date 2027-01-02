package com.alpharip.staffmod.absorptiontimer;

/** Presentation-ready state for one tracked effect. */
public final class AbsorptionTimerView {
    private final AbsorptionTimerEntry entry;
    private final AbsorptionEffectState state;
    private final long remainingMillis;
    private final double progress;

    public AbsorptionTimerView(AbsorptionTimerEntry entry, AbsorptionEffectState state,
            long remainingMillis, double progress) {
        this.entry = entry;
        this.state = state;
        this.remainingMillis = remainingMillis;
        this.progress = progress;
    }

    public AbsorptionTimerEntry getEntry() { return entry; }
    public AbsorptionEffectState getState() { return state; }
    public long getRemainingMillis() { return remainingMillis; }
    public double getProgress() { return progress; }
}