package com.alpharip.staffmod.chattriage;
public final class SystemTriageClock implements TriageClock {
    @Override public long nowMillis() {
        return System.currentTimeMillis();
    }
}
