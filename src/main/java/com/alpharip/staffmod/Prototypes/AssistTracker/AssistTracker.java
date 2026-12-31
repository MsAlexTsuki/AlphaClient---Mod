package com.alpharip.staffmod.prototypes.assisttracker;

public final class AssistTracker {
    private final AssistConfig config;
    private final AssistService service;
    private final AssistGuiModel guiModel;

    public AssistTracker() {
        this(new AssistConfig());
    }

    public AssistTracker(AssistConfig config) {
        this.config = AssistValidator.validate(config);
        this.service = new AssistService(this.config);
        this.guiModel = new AssistGuiModel(service);
    }

    public AssistConfig getConfig() { return config; }
    public AssistService getService() { return service; }
    public AssistGuiModel getGuiModel() { return guiModel; }
}
