package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

/** Mutations must be delegated to existing module and permission services. */
public interface ModuleManagerActionGateway {
    ModuleManagerActionResult setEnabled(String moduleId, boolean enabled);
    ModuleManagerActionResult openSettings(String moduleId);
}