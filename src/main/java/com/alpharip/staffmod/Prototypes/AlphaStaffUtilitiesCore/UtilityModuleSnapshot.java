package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

public final class UtilityModuleSnapshot {
    private final UtilityModuleDescriptor descriptor;
    private final UtilityModuleState state;
    private final boolean enabled;
    public UtilityModuleSnapshot(UtilityModuleDescriptor descriptor, UtilityModuleState state, boolean enabled) {
        this.descriptor = descriptor; this.state = state; this.enabled = enabled;
    }
    public UtilityModuleDescriptor getDescriptor() { return descriptor; }
    public UtilityModuleState getState() { return state; }
    public boolean isEnabled() { return enabled; }
}
