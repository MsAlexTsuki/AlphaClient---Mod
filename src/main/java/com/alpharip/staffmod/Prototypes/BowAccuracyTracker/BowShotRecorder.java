package com.alpharip.staffmod.prototypes.bowaccuracytracker;

/**
 * Integration boundary for a future verified Minecraft bow-hit event adapter.
 * The prototype GUI records outcomes manually; this interface is not wired to Forge events.
 */
public interface BowShotRecorder {
    void onBowHit();
    void onBowMiss();
}