package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Optional private check-in. Deliberately excludes free text and diagnostic questions. */
public final class WellbeingCheckIn {
    private final String id;
    private final BurnoutSubject subject;
    private final int stressRating;
    private final long createdAt;

    public WellbeingCheckIn(String id, BurnoutSubject subject, int stressRating, long createdAt) {
        if (id == null || id.trim().isEmpty() || subject == null
                || stressRating < 1 || stressRating > 5 || createdAt <= 0L) {
            throw new IllegalArgumentException("Invalid check-in.");
        }
        this.id = id.trim();
        this.subject = subject;
        this.stressRating = stressRating;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public BurnoutSubject getSubject() { return subject; }
    public int getStressRating() { return stressRating; }
    public long getCreatedAt() { return createdAt; }
}
