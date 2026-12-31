package com.alpharip.staffmod.prototypes.alphadailychallenges;

import java.time.LocalDate;

/** Injectable date provider, useful for deterministic tests and day-boundary handling. */
public class DailyChallengeClock {
    public LocalDate today() { return LocalDate.now(); }
}
