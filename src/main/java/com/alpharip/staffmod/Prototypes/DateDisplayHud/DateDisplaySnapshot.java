package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.time.LocalDateTime;

/** Immutable display payload produced from one clock reading. */
public final class DateDisplaySnapshot {
    private final String text;
    private final LocalDateTime capturedAt;
    private final DateDisplayConfig config;
    public DateDisplaySnapshot(String text,LocalDateTime capturedAt,DateDisplayConfig config){
        if(text==null||capturedAt==null||config==null)throw new IllegalArgumentException("snapshot fields are required");
        this.text=text;this.capturedAt=capturedAt;this.config=config;
    }
    public String getText(){return text;}
    public LocalDateTime getCapturedAt(){return capturedAt;}
    public DateDisplayConfig getConfig(){return config;}
}
