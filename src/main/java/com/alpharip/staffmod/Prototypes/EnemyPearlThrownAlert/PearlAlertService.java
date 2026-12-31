package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlAlertService {
    public enum Result { ACCEPTED, DISABLED, FRIEND_IGNORED, INVALID, COOLDOWN }
    private final PearlAlertConfig config;
    private final PearlAlertHistory history;
    private final PearlAlertCooldown cooldown;
    private final PearlLandingEstimator estimator = new PearlLandingEstimator(1.0);
    public PearlAlertService(PearlAlertConfig config, PearlAlertHistory history, PearlAlertCooldown cooldown) {
        if (config == null || history == null || cooldown == null) throw new IllegalArgumentException("Dependencies cannot be null");
        this.config=config; this.history=history; this.cooldown=cooldown;
    }
    public synchronized Result onPearlThrown(PearlThrowDetection detection) {
        if (!config.isAlertsEnabled()) return Result.DISABLED;
        if (!PearlAlertValidator.isValid(detection)) return Result.INVALID;
        if (config.isIgnoreFriends() && detection.isFriend()) return Result.FRIEND_IGNORED;
        if (!cooldown.allow(detection.getPlayerId(), detection.getDetectedAtMillis())) return Result.COOLDOWN;
        history.add(new PearlThrowRecord(detection, estimator.estimate(detection)));
        return Result.ACCEPTED;
    }
    public PearlAlertHistory getHistory() { return history; }
    public PearlAlertConfig getConfig() { return config; }
    public synchronized void clearHistory() { history.clear(); cooldown.clear(); }
}
