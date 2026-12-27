package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

public final class SystemReplayClock implements ReplayClock {
    public long currentTimeMillis() { return System.currentTimeMillis(); }
}
