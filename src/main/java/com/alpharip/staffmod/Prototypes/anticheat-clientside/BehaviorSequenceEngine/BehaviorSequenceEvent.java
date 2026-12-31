package com.alpharip.staffmod.staffops.ideas;

/** Caller-supplied ordered behavior observation. */
public final class BehaviorSequenceEvent {
    private final String playerId;
    private final String label;
    private final long timestampMillis;

    public BehaviorSequenceEvent(String playerId, String label, long timestampMillis) {
        if (playerId == null || playerId.trim().isEmpty()
                || label == null || label.trim().isEmpty() || timestampMillis < 0L) {
            throw new IllegalArgumentException("Player, label and non-negative timestamp are required.");
        }
        this.playerId = playerId.trim();
        this.label = label.trim();
        this.timestampMillis = timestampMillis;
    }

    public String getPlayerId() { return playerId; }
    public String getLabel() { return label; }
    public long getTimestampMillis() { return timestampMillis; }
}
