package com.alpharip.staffmod.prototypes.bowaccuracytracker;

public final class BowAccuracyTracker {
    private final BowAccuracyConfig config;
    private final BowAccuracyService service;
    private final BowAccuracyGuiModel guiModel;

    public BowAccuracyTracker() {
        this(new BowAccuracyConfig());
    }

    public BowAccuracyTracker(BowAccuracyConfig config) {
        this.config = BowAccuracyValidator.validate(config);
        this.service = new BowAccuracyService(this.config);
        this.guiModel = new BowAccuracyGuiModel(service);
    }

    public BowAccuracyConfig getConfig() { return config; }
    public BowAccuracyService getService() { return service; }
    public BowAccuracyGuiModel getGuiModel() { return guiModel; }
    public BowAccuracyGui createGui() { return new BowAccuracyGui(this); }
}