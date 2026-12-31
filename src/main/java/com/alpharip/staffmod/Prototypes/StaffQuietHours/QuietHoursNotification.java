package com.alpharip.staffmod.Prototypes.StaffQuietHours;

/** Notification metadata supplied by the existing notification system. */
public final class QuietHoursNotification {
    private final String id;
    private final String category;
    private final boolean critical;

    public QuietHoursNotification(String id, String category, boolean critical) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("id");
        this.id = id.trim();
        this.category = category == null ? "GENERAL" : category.trim();
        this.critical = critical;
    }
    public String getId() { return id; }
    public String getCategory() { return category; }
    public boolean isCritical() { return critical; }
}
