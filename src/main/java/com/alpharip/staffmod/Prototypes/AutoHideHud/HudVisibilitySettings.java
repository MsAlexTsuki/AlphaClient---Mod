package com.alpharip.staffmod.autohidehud;

/** Preserves the source defaults and carries caller-controlled presentation metadata. */
public final class HudVisibilitySettings {
    private final boolean enabled; private final String category; private final String style;
    public HudVisibilitySettings(boolean enabled, String category, String style) { this.enabled=enabled; this.category=category; this.style=style; }
    public boolean isEnabled(){return enabled;} public String getCategory(){return category;} public String getStyle(){return style;}
}
