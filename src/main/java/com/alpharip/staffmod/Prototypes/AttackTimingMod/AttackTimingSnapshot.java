package com.alpharip.staffmod.attacktimingmod;

/** Immutable point-in-time state; it is not a server-confirmed attack event. */
public final class AttackTimingSnapshot {
    private final long sequence;
    private final long capturedAt;
    private final AttackTimingStatus status;

    public AttackTimingSnapshot(long sequence, long capturedAt, AttackTimingStatus status) {
        if (sequence < 0L || capturedAt < 0L || status == null) {
            throw new IllegalArgumentException("Invalid attack timing snapshot.");
        }
        this.sequence = sequence;
        this.capturedAt = capturedAt;
        this.status = status;
    }

    public static AttackTimingSnapshot hidden(long sequence, long capturedAt) {
        return new AttackTimingSnapshot(sequence, capturedAt, AttackTimingStatus.HIDDEN);
    }

    public long getSequence() { return sequence; }
    public long getCapturedAt() { return capturedAt; }
    public AttackTimingStatus getStatus() { return status; }
}
