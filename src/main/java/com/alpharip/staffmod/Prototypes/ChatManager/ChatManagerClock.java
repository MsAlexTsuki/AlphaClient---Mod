package com.alpharip.staffmod.chatmanager;

/** Injectable time source for deterministic event timestamps and tests. */
public interface ChatManagerClock {
    long currentTimeMillis();
}