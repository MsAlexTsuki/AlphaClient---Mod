package com.alpharip.staffmod.chatmanager;

/** Production clock adapter backed by the system wall clock. */
public final class SystemChatManagerClock implements ChatManagerClock {
    @Override public long currentTimeMillis() { return System.currentTimeMillis(); }
}