package com.alpharip.staffmod.chatkeywordalerts;

/** Injectable time source used for alert IDs and cooldown calculations. */
public interface ChatKeywordAlertClock {
    long currentTimeMillis();
}