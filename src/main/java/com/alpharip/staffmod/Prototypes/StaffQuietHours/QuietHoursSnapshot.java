package com.alpharip.staffmod.Prototypes.StaffQuietHours;

/** Immutable view of the current settings and evaluation state. */
public final class QuietHoursSnapshot {
    private final QuietHoursConfig config;
    private final boolean quietNow;
    private final long revision;
    public QuietHoursSnapshot(QuietHoursConfig config, boolean quietNow, long revision) {
        if (config == null) throw new IllegalArgumentException("config");
        this.config = config; this.quietNow = quietNow; this.revision = revision;
    }
    public QuietHoursConfig getConfig() { return config; }
    public boolean isQuietNow() { return quietNow; }
    public long getRevision() { return revision; }
}
