package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownValidator {
    private RodCooldownValidator() { }
    public static boolean isValidContext(String context) {
        return context != null && !context.trim().isEmpty() && context.length() <= 80;
    }
    public static boolean isValidDuration(long durationMillis) {
        return durationMillis >= 250L && durationMillis <= 60000L;
    }
}
