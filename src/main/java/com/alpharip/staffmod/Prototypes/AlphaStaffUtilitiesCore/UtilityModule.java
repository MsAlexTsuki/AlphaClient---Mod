package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

/** Contract implemented by a StaffOps utility adapter. */
public interface UtilityModule {
    UtilityModuleDescriptor getDescriptor();
    UtilityModuleState getState();
    boolean isEnabled();
    UtilityActionResult execute(UtilityAction action, UtilityExecutionContext context);
}
