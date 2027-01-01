package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Describes the optional entry added to the existing Mods menu. */
public final class ModuleManagerMenuExtension {
    public static final String ENTRY_ID = "alpha-module-manager";
    public static final String ENTRY_LABEL = "MODULE MANAGER";
    public static final String HOST_MENU_ID = "alpha-mod-menu";
    private final boolean enabled;
    public ModuleManagerMenuExtension(boolean enabled) { this.enabled = enabled; }
    public String getEntryId() { return ENTRY_ID; }
    public String getEntryLabel() { return ENTRY_LABEL; }
    public String getHostMenuId() { return HOST_MENU_ID; }
    public boolean isEnabled() { return enabled; }
}