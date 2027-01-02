package com.alpharip.staffmod.chattimestampmod;
import java.util.TimeZone;
public final class ChatTimestampZone {
    private final String id;
    public ChatTimestampZone(String id) {
        if (id == null || id.trim().isEmpty() || !isKnown(id))
            throw new IllegalArgumentException("Unknown time zone: " + id);
        this.id = id;
    }
    private boolean isKnown(String value) {
        for (String candidate : TimeZone.getAvailableIDs()) if (candidate.equals(value)) return true;
        return "UTC".equals(value) || "GMT".equals(value);
    }
    public String getId() { return id; }
    public TimeZone toTimeZone() { return TimeZone.getTimeZone(id); }
}
