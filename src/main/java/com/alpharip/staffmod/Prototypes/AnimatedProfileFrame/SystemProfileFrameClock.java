package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Uses monotonic elapsed time rather than wall-clock time. */
public final class SystemProfileFrameClock implements ProfileFrameClock {
    private final long originNanos = System.nanoTime();

    @Override
    public long nowMillis() {
        return (System.nanoTime() - originNanos) / 1000000L;
    }
}
