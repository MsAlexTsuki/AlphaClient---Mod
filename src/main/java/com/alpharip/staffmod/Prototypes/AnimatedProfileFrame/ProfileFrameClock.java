package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Injectable monotonic-time boundary for deterministic playback calculations. */
public interface ProfileFrameClock {
    long nowMillis();
}
