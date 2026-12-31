package com.alpharip.staffmod.prototypes.datedisplayhud;

import java.util.Optional;

/** Standalone date-only HUD prototype; no module registration is performed here. */
public final class DateDisplayHud {
    public static final String NAME = "Date Display HUD";
    public static final String CATEGORY = "HUD/time";
    public static final String STATUS = "PROTOTYPE";

    private DateDisplayConfig config;
    private final DateDisplayService service;

    public DateDisplayHud() {
        this(new DateDisplayConfigBuilder().setEnabled(false).setStyle(DateDisplayStyle.DATE).build(),
                new SystemDateDisplayClock());
    }

    public DateDisplayHud(DateDisplayConfig config, DateDisplayClock clock) {
        if (config == null || clock == null) throw new IllegalArgumentException("config and clock are required");
        this.config = config;
        this.service = new DateDisplayService(clock, new DateDisplayFormatter());
    }

    public DateDisplayConfig getConfig() { return config; }

    public void setConfig(DateDisplayConfig config) {
        if (config == null) throw new IllegalArgumentException("config is required");
        DateDisplayValidator.validate(config);
        this.config = config;
    }

    public Optional<DateDisplaySnapshot> createSnapshot() {
        if (!config.isEnabled()) return Optional.empty();
        return Optional.of(service.createSnapshot(config));
    }
}
