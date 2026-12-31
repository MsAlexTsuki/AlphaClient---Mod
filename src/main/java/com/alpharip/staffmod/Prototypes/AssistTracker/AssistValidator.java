package com.alpharip.staffmod.prototypes.assisttracker;

public final class AssistValidator {
    private AssistValidator() { }

    public static AssistConfig validate(AssistConfig config) {
        if (config == null) throw new IllegalArgumentException("config must not be null");
        if (config.getContributionWindowMillis() <= 0L)
            throw new IllegalArgumentException("contribution window must be positive");
        if (!isFinite(config.getMinimumDamage()) || config.getMinimumDamage() <= 0.0D)
            throw new IllegalArgumentException("minimum damage must be finite and positive");
        if (config.getMaximumTrackedVictims() < 1)
            throw new IllegalArgumentException("maximum tracked victims must be at least one");
        if (config.getMaximumHistoryRecords() < 1)
            throw new IllegalArgumentException("maximum history records must be at least one");
        return config;
    }

    public static boolean isValidDamageEvent(DamageEvent event) {
        return event != null && notBlank(event.getVictimId()) && notBlank(event.getVictimName())
                && notBlank(event.getAttackerId()) && notBlank(event.getAttackerName())
                && !event.getVictimId().equals(event.getAttackerId())
                && isFinite(event.getDamage()) && event.getDamage() > 0.0D
                && event.getTimestamp() >= 0L;
    }

    private static boolean notBlank(String value) { return value != null && !value.trim().isEmpty(); }
    private static boolean isFinite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
