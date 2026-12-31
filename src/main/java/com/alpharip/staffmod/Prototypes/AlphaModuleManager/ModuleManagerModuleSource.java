package com.alpharip.staffmod.Prototypes.AlphaModuleManager;

import java.util.List;

/** Read-only adapter over the existing AlphaModuleRegistry and current menu state. */
public interface ModuleManagerModuleSource {
    List<ModuleManagerMenuModule> getModules();
}