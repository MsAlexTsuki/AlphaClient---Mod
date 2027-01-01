package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Optional query bounds for one subject's observation history. */
public final class ObservationQuery {
    private final long from;
    private final long to;
    private final BurnoutSignalType type;

    public ObservationQuery(long from, long to, BurnoutSignalType type) {
        if (from < 0L || to < from) throw new IllegalArgumentException("Invalid query interval.");
        this.from = from;
        this.to = to;
        this.type = type;
    }

    public long getFrom() { return from; }
    public long getTo() { return to; }
    public BurnoutSignalType getType() { return type; }
}
