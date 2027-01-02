package com.alpharip.staffmod.chathistory;

/** System-clock implementation of ChatHistoryClock. */
public final class SystemChatHistoryClock implements ChatHistoryClock {
    @Override public long currentTimeMillis() { return System.currentTimeMillis(); }
}