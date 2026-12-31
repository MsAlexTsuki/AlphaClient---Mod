package com.alpharip.staffmod.Prototypes.StaffQuietHours;

/** Contract for a future Minecraft 1.8.9 screen implementation. */
public interface QuietHoursGuiAdapter {
    void open(QuietHoursGuiModel model);
    void showValidationError(String message);
}
