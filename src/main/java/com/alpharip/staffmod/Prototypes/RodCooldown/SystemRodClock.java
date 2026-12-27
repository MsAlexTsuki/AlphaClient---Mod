package com.alpharip.staffmod.prototypes.rodcooldown;

public final class SystemRodClock implements RodClock {
    @Override public long now() { return System.currentTimeMillis(); }
}
