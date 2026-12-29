package com.alpharip.staffmod.attacktimingmod;

/** Wall-clock timestamp provider; timestamps are diagnostic only. */
public final class SystemAttackTimingClock implements AttackTimingClock {
    @Override
    public long now() {
        return Math.max(0L, System.currentTimeMillis());
    }
}
