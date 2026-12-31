package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.time.LocalDateTime;
import java.util.Locale;

/** Deterministic preview text; uses a fixed date rather than implying live runtime data. */
public final class DateDisplayPreview {
    private final DateDisplayFormatter formatter=new DateDisplayFormatter();
    public String create(DateDisplayConfig config){
        return formatter.format(LocalDateTime.of(2026,1,15,12,0),config,Locale.ENGLISH);
    }
}
