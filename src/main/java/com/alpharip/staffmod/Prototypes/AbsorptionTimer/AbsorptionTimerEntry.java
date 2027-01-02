package com.alpharip.staffmod.absorptiontimer;

/** A tracked effect with pause bookkeeping; immutable effect identity is retained. */
public final class AbsorptionTimerEntry {
    private final AbsorptionEffect effect;
    private final boolean paused;
    private final long pausedAtMillis;
    private final long accumulatedPauseMillis;

    public AbsorptionTimerEntry(AbsorptionEffect effect, boolean paused,
            long pausedAtMillis, long accumulatedPauseMillis) {
        this.effect = effect;
        this.paused = paused;
        this.pausedAtMillis = pausedAtMillis;
        this.accumulatedPauseMillis = accumulatedPauseMillis;
    }

    public AbsorptionEffect getEffect() { return effect; }
    public boolean isPaused() { return paused; }
    public long getPausedAtMillis() { return pausedAtMillis; }
    public long getAccumulatedPauseMillis() { return accumulatedPauseMillis; }
}