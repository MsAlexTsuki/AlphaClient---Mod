package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Host callbacks supplied by the existing AlphaModMenu integration. */
public interface ModuleManagerMenuHost {
    void openModuleManager(ModuleManagerNavigationRequest request);
    void returnToModsMenu();
}