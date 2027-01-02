package com.alpharip.staffmod.chattimestampmod;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public final class ChatTimestampFormatter {
    public String format(long timestamp, ChatTimestampFormat format, ChatTimestampZone zone) {
        if (timestamp < 0L || format == null || zone == null)
            throw new IllegalArgumentException("Timestamp, format and zone are required");
        if (format.isRelative()) return "now";
        SimpleDateFormat formatter = new SimpleDateFormat(format.getPattern(), Locale.ROOT);
        formatter.setTimeZone(zone.toTimeZone());
        return formatter.format(new Date(timestamp));
    }
}
