package com.alpharip.staffmod.prototypes.reactiontimetest;

/** Text and display state derived from the service for UI implementations. */
public final class ReactionTimeGuiModel {
    private final ReactionTimeService service;
    public ReactionTimeGuiModel(ReactionTimeService service) {
        if (service == null) throw new IllegalArgumentException("service must not be null");
        this.service = service;
    }
    public ReactionTimeSnapshot snapshot() { return service.snapshot(); }
    public String getMainInstruction() {
        ReactionTimePhase phase = snapshot().getPhase();
        switch (phase) {
            case IDLE: return "Press Start to begin";
            case WAITING: return "Wait for GREEN...";
            case READY: return "CLICK NOW!";
            case RESULT: return "Trial complete - continue when ready";
            case FALSE_START: return "False start - continue to retry";
            case FINISHED: return "Session complete";
            case CANCELLED: return "Session cancelled";
            default: return "Ready";
        }
    }
    public String getLastResultText() {
        ReactionTimeSnapshot state = snapshot();
        if (state.wasLastFalseStart()) return "False start";
        return state.getLastReactionMillis() < 0L ? "-- ms" : state.getLastReactionMillis() + " ms";
    }
    public String getSummaryText() {
        ReactionTimeSnapshot state = snapshot();
        return "Trials " + state.getCompletedTrials() + "/" + state.getTotalTrials()
                + " | Best " + format(state.getBestMillis())
                + " | Average " + format(state.getAverageMillis());
    }
    private static String format(long millis) { return millis < 0L ? "--" : millis + " ms"; }
}
