package com.alpharip.staffmod.autohidehud;

/** Explicit rule: hide the HUD when a supplied signal equals the configured value. */
public final class HudVisibilityRule {
    private final String id, signalKey, description; private final boolean expectedActive, enabled;
    public HudVisibilityRule(String id,String signalKey,String description,boolean expectedActive,boolean enabled){this.id=id;this.signalKey=signalKey;this.description=description;this.expectedActive=expectedActive;this.enabled=enabled;}
    public String getId(){return id;} public String getSignalKey(){return signalKey;} public String getDescription(){return description;} public boolean isExpectedActive(){return expectedActive;} public boolean isEnabled(){return enabled;}
}
