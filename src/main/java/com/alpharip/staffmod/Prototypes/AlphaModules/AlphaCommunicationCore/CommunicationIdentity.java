package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.Objects;

/** Identity supplied by the caller; this class does not authenticate it. */
public final class CommunicationIdentity {
    private final String id;
    private final String displayName;

    public CommunicationIdentity(String id, String displayName) {
        this.id = Objects.requireNonNull(id, "id");
        this.displayName = Objects.requireNonNull(displayName, "displayName");
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof CommunicationIdentity)) return false;
        CommunicationIdentity that = (CommunicationIdentity) other;
        return id.equals(that.id) && displayName.equals(that.displayName);
    }

    @Override public int hashCode() { return Objects.hash(id, displayName); }
}
