package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.service;

/** Result shape for a future transport adapter. */
public final class SocialRequestTransportResult {
    private final boolean accepted;
    private final String detail;
    public SocialRequestTransportResult(boolean accepted, String detail) {
        this.accepted = accepted;
        this.detail = detail == null ? "" : detail;
    }
    public boolean isAccepted() { return accepted; }
    public String getDetail() { return detail; }
}
