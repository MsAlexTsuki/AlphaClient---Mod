package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

public final class ReplaySearchQuery {
    private final String text;
    public ReplaySearchQuery(String text) { this.text = text == null ? "" : text.trim().toLowerCase(); }
    public String getText() { return text; }
}
