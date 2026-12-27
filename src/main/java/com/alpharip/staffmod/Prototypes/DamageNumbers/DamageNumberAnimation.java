package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumberAnimation {
    private DamageNumberAnimation() { }
    public static float progress(long ageMillis, long lifetimeMillis) {
        if (lifetimeMillis <= 0L) return 1.0F;
        return Math.max(0.0F, Math.min(1.0F, (float) ageMillis / (float) lifetimeMillis));
    }
    public static float verticalOffset(long ageMillis, long lifetimeMillis, float rise) {
        float p = progress(ageMillis, lifetimeMillis);
        return rise * (p * p);
    }
    public static float alpha(long ageMillis, long lifetimeMillis) {
        float p = progress(ageMillis, lifetimeMillis);
        return p < 0.72F ? 1.0F : Math.max(0.0F, (1.0F - p) / 0.28F);
    }
}