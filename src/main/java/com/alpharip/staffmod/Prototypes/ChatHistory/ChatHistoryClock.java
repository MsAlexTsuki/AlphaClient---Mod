package com.alpharip.staffmod.chathistory;

/** Injectable time source for deterministic capture and time-range queries. */
public interface ChatHistoryClock {
    long currentTimeMillis();
}