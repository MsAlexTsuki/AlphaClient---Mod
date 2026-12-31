package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.time.LocalDateTime;

public final class SystemDateDisplayClock implements DateDisplayClock {
    @Override public LocalDateTime now(){return LocalDateTime.now();}
}
