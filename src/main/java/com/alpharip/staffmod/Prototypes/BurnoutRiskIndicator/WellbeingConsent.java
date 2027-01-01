package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Immutable consent record; it contains no health diagnosis or free-text note. */
public final class WellbeingConsent {
    private final BurnoutSubject subject;
    private final ConsentStatus status;
    private final long changedAt;

    public WellbeingConsent(BurnoutSubject subject, ConsentStatus status, long changedAt) {
        if (subject == null || status == null || changedAt < 0L) {
            throw new IllegalArgumentException("Valid subject, status and timestamp are required.");
        }
        this.subject = subject;
        this.status = status;
        this.changedAt = changedAt;
    }

    public BurnoutSubject getSubject() { return subject; }
    public ConsentStatus getStatus() { return status; }
    public long getChangedAt() { return changedAt; }
    public boolean isActive() { return status == ConsentStatus.ACTIVE; }
}
