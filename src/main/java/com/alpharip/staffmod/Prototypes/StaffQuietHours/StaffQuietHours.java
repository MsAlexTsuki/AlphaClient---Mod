package com.alpharip.staffmod.Prototypes.StaffQuietHours;

import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for the original Staff Quiet Hours idea. */
public final class StaffQuietHours {
    public static final String NAME = "Staff Quiet Hours";
    public static final String CATEGORY = "StaffMods";
    public static final String STATUS = "NEW";
    public static final String REQUIRED_ACCESS = "Unconfirmed";

    private final QuietHoursController controller;
    private final List<String> records = new ArrayList<String>();

    public StaffQuietHours() {
        this(new QuietHoursController());
    }

    StaffQuietHours(QuietHoursController controller) {
        if (controller == null) throw new IllegalArgumentException("controller");
        this.controller = controller;
    }

    public synchronized void configure(LocalTime start, LocalTime end, ZoneId zone) {
        controller.configureDaily(start, end, zone);
    }

    public synchronized void disable() {
        controller.disable();
    }

    public synchronized boolean isQuiet(Instant instant) {
        return controller.isQuiet(instant);
    }

    public synchronized boolean isEnabled() {
        return controller.getSnapshot().getConfig().isEnabled();
    }

    public synchronized void addRecord(String record) {
        if (record != null && !record.trim().isEmpty()) records.add(record);
    }

    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public synchronized void clearRecords() {
        records.clear();
    }

    public QuietHoursController getController() {
        return controller;
    }
}
