package com.alpharip.staffmod.prototypes.reactiontimetest;

/**
 * Entry point for the standalone Reaction Time Test prototype.
 * All state is local and in-memory; no Supabase or server dependency is used.
 */
public final class ReactionTimeTest {
    public static final String NAME = "Reaction Time Test";
    public static final String CATEGORY = "Practice";
    public static final String STATUS = "PROTOTYPE";
    public static final boolean REQUIRES_SUPABASE = false;
    public static final boolean REQUIRES_SERVER_SUPPORT = false;

    private final ReactionTimeService service;
    private final ReactionTimeGuiModel guiModel;

    public ReactionTimeTest() { this(new ReactionTimeConfig()); }
    public ReactionTimeTest(ReactionTimeConfig config) {
        service = new ReactionTimeService(config);
        guiModel = new ReactionTimeGuiModel(service);
    }
    public ReactionTimeService getService() { return service; }
    public ReactionTimeGuiModel getGuiModel() { return guiModel; }
}
