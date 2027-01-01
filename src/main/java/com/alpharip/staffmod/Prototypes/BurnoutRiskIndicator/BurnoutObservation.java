package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Immutable numeric observation associated with a pseudonymous subject. */
public final class BurnoutObservation {
    private final String id;
    private final BurnoutSubject subject;
    private final BurnoutSignalType type;
    private final BurnoutSignalSource source;
    private final double value;
    private final long observedAt;

    public BurnoutObservation(String id, BurnoutSubject subject, BurnoutSignalType type,
                              BurnoutSignalSource source, double value, long observedAt) {
        if (id == null || id.trim().isEmpty() || subject == null || type == null
                || source == null || Double.isNaN(value) || Double.isInfinite(value)
                || value < 0.0D || observedAt < 0L) {
            throw new IllegalArgumentException("Invalid observation fields.");
        }
        if (type == BurnoutSignalType.SELF_REPORTED_STRESS && (value < 1.0D || value > 5.0D)) {
            throw new IllegalArgumentException("Self-reported stress must be between 1 and 5.");
        }
        this.id = id.trim();
        this.subject = subject;
        this.type = type;
        this.source = source;
        this.value = value;
        this.observedAt = observedAt;
    }

    public String getId() { return id; }
    public BurnoutSubject getSubject() { return subject; }
    public BurnoutSignalType getType() { return type; }
    public BurnoutSignalSource getSource() { return source; }
    public double getValue() { return value; }
    public long getObservedAt() { return observedAt; }
}
