package com.alpharip.staffmod.Prototypes.StaffQuietHours;

/** Integration boundary for the established StaffMods authorization layer. */
public interface QuietHoursAccess {
    boolean canViewQuietHours();
    boolean canChangeQuietHours();
}
