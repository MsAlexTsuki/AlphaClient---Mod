package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

/**
 * Integration boundary for the existing Alpha staff authorization and module
 * toggle. No rank mapping is implemented or inferred by this prototype.
 */
public interface CoachingAccess {
    boolean hasPermission();
    boolean isModuleEnabled();

    /** Safe default: access is denied until an approved adapter is supplied. */
    CoachingAccess DENY_ALL = new CoachingAccess() {
        @Override public boolean hasPermission() { return false; }
        @Override public boolean isModuleEnabled() { return false; }
    };
}
