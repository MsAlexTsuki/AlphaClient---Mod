package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class UtilityCoreSnapshot {
    private final boolean enabled;
    private final List<UtilityModuleSnapshot> modules;
    public UtilityCoreSnapshot(boolean enabled, List<UtilityModuleSnapshot> modules) {
        this.enabled = enabled;
        this.modules = Collections.unmodifiableList(new ArrayList<UtilityModuleSnapshot>(modules));
    }
    public boolean isEnabled() { return enabled; }
    public List<UtilityModuleSnapshot> getModules() { return modules; }
}
