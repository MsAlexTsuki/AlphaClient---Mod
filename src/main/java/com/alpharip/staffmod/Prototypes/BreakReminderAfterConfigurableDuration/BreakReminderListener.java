package com.alpharip.staffmod.prototypes.breakreminder;

/** Observer contract for timer lifecycle and reminder events. */
public interface BreakReminderListener {
    void onBreakReminderEvent(BreakReminderEvent event);
}
