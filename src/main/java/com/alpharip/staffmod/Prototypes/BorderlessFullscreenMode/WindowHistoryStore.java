package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.List;

/** Storage contract for transition history. */
public interface WindowHistoryStore {
    void append(WindowTransitionRecord record);
    List<WindowTransitionRecord> newestFirst();
}
