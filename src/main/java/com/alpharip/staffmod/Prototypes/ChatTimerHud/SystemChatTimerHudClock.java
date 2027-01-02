package com.alpharip.staffmod.chattimerhud;
public final class SystemChatTimerHudClock implements ChatTimerHudClock {
    @Override
    public long nowMillis() { return System.currentTimeMillis(); }
}
