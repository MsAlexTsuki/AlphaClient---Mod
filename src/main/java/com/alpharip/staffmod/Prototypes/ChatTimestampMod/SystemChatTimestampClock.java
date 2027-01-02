package com.alpharip.staffmod.chattimestampmod;
public final class SystemChatTimestampClock implements ChatTimestampClock {
    @Override public long nowMillis() { return System.currentTimeMillis(); }
}
