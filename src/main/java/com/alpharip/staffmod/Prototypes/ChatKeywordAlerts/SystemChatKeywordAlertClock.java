package com.alpharip.staffmod.chatkeywordalerts;

/** System-clock implementation of the alert clock boundary. */
public final class SystemChatKeywordAlertClock implements ChatKeywordAlertClock {
    @Override
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}