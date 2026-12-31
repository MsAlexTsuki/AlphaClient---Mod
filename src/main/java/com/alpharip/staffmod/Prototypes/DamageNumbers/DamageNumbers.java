package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumbers {
    private final DamageNumberConfig config;
    private final DamageNumberHistory history;
    private final DamageNumberService service;
    private final DamageNumberGuiModel guiModel;
    public DamageNumbers() {
        this(new DamageNumberConfig());
    }
    public DamageNumbers(DamageNumberConfig config) {
        if (config == null) throw new IllegalArgumentException("config must not be null");
        this.config = config;
        this.history = new DamageNumberHistory(config.getMaximumHistory());
        this.service = new DamageNumberService(config, history);
        this.guiModel = new DamageNumberGuiModel(service);
    }
    public DamageNumberConfig getConfig() { return config; }
    public DamageNumberHistory getHistory() { return history; }
    public DamageNumberService getService() { return service; }
    public DamageNumberGuiModel getGuiModel() { return guiModel; }
}