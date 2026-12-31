package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import com.alpharip.staffmod.staffops.ideas.BreadcrumbPathRecorder;

/** Composition root for the standalone breadcrumb recorder prototype. */
public final class BreadcrumbRecorderModule {
    private final BreadcrumbPathRecorder legacySettings;
    private final BreadcrumbRecorderService service;
    private final BreadcrumbRecorderController controller;

    public BreadcrumbRecorderModule(BreadcrumbPathRecorder legacySettings,
            BreadcrumbPositionSource positionSource, BreadcrumbPathStore store, BreadcrumbClock clock) {
        if (legacySettings == null) throw new IllegalArgumentException("legacySettings are required.");
        BreadcrumbRecorderSettings settings = new BreadcrumbSettingsValidator().toSettings(legacySettings);
        this.legacySettings = legacySettings;
        this.service = new BreadcrumbRecorderService(settings, store, clock);
        this.controller = new BreadcrumbRecorderController(service, positionSource);
    }
    public BreadcrumbRecorderController getController() { return controller; }
    public BreadcrumbRecorderService getService() { return service; }
    public BreadcrumbPathRecorder getLegacySettings() { return legacySettings; }
}
