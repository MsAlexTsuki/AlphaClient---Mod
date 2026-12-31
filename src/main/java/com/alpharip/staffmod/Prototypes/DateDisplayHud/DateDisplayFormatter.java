package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/** Formats only the calendar date; no time-of-day value is appended. */
public final class DateDisplayFormatter {
    public String format(LocalDateTime dateTime, DateDisplayConfig config, Locale locale) {
        if(dateTime==null||config==null) throw new IllegalArgumentException("dateTime and config are required");
        Locale safeLocale=locale==null?Locale.getDefault():locale;
        String pattern=config.getFormat()==DateDisplayFormat.CUSTOM
                ? config.getCustomPattern() : config.getFormat().getPattern();
        if(config.getStyle()==DateDisplayStyle.COMPACT && config.getFormat()!=DateDisplayFormat.CUSTOM)
            pattern="dd.MM.yy";
        if(config.getStyle()==DateDisplayStyle.WEEKDAY_DATE)
            pattern="EEEE, "+pattern;
        return DateTimeFormatter.ofPattern(pattern,safeLocale).format(dateTime);
    }
}
