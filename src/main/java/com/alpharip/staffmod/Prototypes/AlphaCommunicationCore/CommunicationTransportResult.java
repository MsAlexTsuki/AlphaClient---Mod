package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

public final class CommunicationTransportResult {
    private final boolean accepted;
    private final String message;

    private CommunicationTransportResult(boolean accepted, String message) {
        this.accepted = accepted;
        this.message = message;
    }

    public static CommunicationTransportResult accepted() {
        return new CommunicationTransportResult(true, "Accepted locally.");
    }

    public static CommunicationTransportResult rejected(String reason) {
        return new CommunicationTransportResult(false, reason == null ? "Rejected." : reason);
    }

    public boolean isAccepted() { return accepted; }
    public String getMessage() { return message; }
}
