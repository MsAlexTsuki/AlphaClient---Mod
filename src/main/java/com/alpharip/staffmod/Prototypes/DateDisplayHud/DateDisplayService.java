package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.time.LocalDateTime;
import java.util.Locale;

/** Coordinates one clock reading and date formatting. */
public final class DateDisplayService {
    private final DateDisplayClock clock;
    private final DateDisplayFormatter formatter;
    public DateDisplayService(DateDisplayClock clock,DateDisplayFormatter formatter){
        if(clock==null||formatter==null)throw new IllegalArgumentException("clock and formatter are required");
        this.clock=clock;this.formatter=formatter;
    }
    public DateDisplaySnapshot createSnapshot(DateDisplayConfig config){
        DateDisplayValidator.validate(config);
        LocalDateTime now=clock.now();
        return new DateDisplaySnapshot(formatter.format(now,config,Locale.getDefault()),now,config);
    }
}
