package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Bridge boundary; production code must implement this against the existing Mods menu. */
public interface ModuleManagerMenuAdapter {
    ModuleManagerDashboardSnapshot createSnapshot(ModuleManagerModuleSource source,
            ModuleManagerMenuController controller, ModuleManagerSession session);
    ModuleManagerActionResult execute(ModuleManagerAction action, String moduleId,
            ModuleManagerActionGateway gateway);
    void navigate(ModuleManagerMenuHost host, ModuleManagerNavigationRequest request);
}