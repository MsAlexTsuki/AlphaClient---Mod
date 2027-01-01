package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Pseudonymous subject key. Use a stable internal ID, never a display name. */
public final class BurnoutSubject {
    private final String id;

    public BurnoutSubject(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject ID is required.");
        }
        this.id = id.trim();
    }

    public String getId() { return id; }

    @Override public boolean equals(Object other) {
        return other instanceof BurnoutSubject && id.equals(((BurnoutSubject) other).id);
    }

    @Override public int hashCode() { return id.hashCode(); }
    @Override public String toString() { return "BurnoutSubject[" + id + "]"; }
}
