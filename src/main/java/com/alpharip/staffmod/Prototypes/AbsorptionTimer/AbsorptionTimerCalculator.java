package com.alpharip.staffmod.absorptiontimer;

/** Pure timing calculations shared by the service and future renderers. */
public final class AbsorptionTimerCalculator {
    public long remainingMillis(AbsorptionTimerEntry entry, long nowMillis) {
        if (entry == null || entry.getEffect() == null) { return 0L; }
        if (entry.isPaused()) {
            return Math.max(0L, entry.getEffect().getExpiresAtMillis()
                - entry.getPausedAtMillis() - entry.getAccumulatedPauseMillis());
        }
        return Math.max(0L, entry.getEffect().getExpiresAtMillis()
            - nowMillis - entry.getAccumulatedPauseMillis());
    }

    public double progress(AbsorptionTimerEntry entry, long nowMillis) {
        if (entry == null || entry.getEffect() == null) { return 0.0D; }
        long duration = entry.getEffect().getExpiresAtMillis()
            - entry.getEffect().getStartedAtMillis();
        if (duration <= 0L) { return 0.0D; }
        long elapsed = duration - remainingMillis(entry, nowMillis);
        return Math.max(0.0D, Math.min(1.0D, (double) elapsed / (double) duration));
    }
}