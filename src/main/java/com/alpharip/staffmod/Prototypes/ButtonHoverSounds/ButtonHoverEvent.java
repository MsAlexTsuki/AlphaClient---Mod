package com.alpharip.staffmod.buttonhoversounds;

/** Immutable pointer transition; only ENTER events are eligible for playback. */
public final class ButtonHoverEvent {
    public enum Type {
        ENTER,
        EXIT,
        SCREEN_CHANGED
    }

    private final Type type;
    private final ButtonHoverTarget target;
    private final long timestamp;

    public ButtonHoverEvent(Type type, ButtonHoverTarget target, long timestamp) {
        if (type == null || timestamp < 0L) {
            throw new IllegalArgumentException("Invalid hover event.");
        }
        if (type == Type.ENTER && target == null) {
            throw new IllegalArgumentException("Enter events require a target.");
        }
        this.type = type;
        this.target = target;
        this.timestamp = timestamp;
    }

    public Type getType() { return type; }
    public ButtonHoverTarget getTarget() { return target; }
    public long getTimestamp() { return timestamp; }
}
