package com.alpharip.staffmod.autohidehud;

/** A condition value supplied by a future host adapter or explicit caller. */
public final class HudVisibilitySignal {
    private final String key; private final boolean active;
    public HudVisibilitySignal(String key,boolean active){this.key=key;this.active=active;} public String getKey(){return key;} public boolean isActive(){return active;}
}
