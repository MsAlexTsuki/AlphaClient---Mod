package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.time.LocalDateTime;

/** Injectable clock boundary for deterministic formatting tests. */
public interface DateDisplayClock {
    LocalDateTime now();
}
