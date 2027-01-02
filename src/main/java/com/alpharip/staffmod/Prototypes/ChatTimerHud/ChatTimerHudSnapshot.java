package com.alpharip.staffmod.chattimerhud;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable HUD state captured at one clock timestamp. */
public final class ChatTimerHudSnapshot {
    private final long capturedAtMillis;
    private final boolean enabled;
    private final List<ChatTimerHudDisplayEntry> entries;
    private final int totalTimers;
    public ChatTimerHudSnapshot(long capturedAtMillis, boolean enabled,
            List<ChatTimerHudDisplayEntry> entries, int totalTimers) {
        if (entries == null || totalTimers < entries.size())
            throw new IllegalArgumentException("Invalid snapshot");
        this.capturedAtMillis = capturedAtMillis;
        this.enabled = enabled;
        this.entries = Collections.unmodifiableList(
                new ArrayList<ChatTimerHudDisplayEntry>(entries));
        this.totalTimers = totalTimers;
    }
    public long getCapturedAtMillis() { return capturedAtMillis; }
    public boolean isEnabled() { return enabled; }
    public List<ChatTimerHudDisplayEntry> getEntries() { return entries; }
    public int getTotalTimers() { return totalTimers; }
}
