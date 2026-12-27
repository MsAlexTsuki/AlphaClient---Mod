package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

/** Production adapter boundary. The prototype does not resolve ranks or permissions. */
public interface UtilityAccessPolicy {
    boolean canExecute(String actorId, UtilityModuleDescriptor module, UtilityAction action);
}
