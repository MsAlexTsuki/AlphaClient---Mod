package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.List;

/** Inspects the actual configured module state and permission provider. */
public final class UseModuleDiagnostics {
    public List<String> inspect(UseModule module) {
        if (module == null) {
            return java.util.Collections.singletonList("Module missing");
        }
        return new UseDiagnostics().inspect(
                module.getSettings(),
                module.getRules(),
                module.getPermission());
    }
}
