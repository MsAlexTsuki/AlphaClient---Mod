package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.List;

/** Runtime adapter contract for discovering connected displays. */
public interface DisplayProvider {
    List<DisplayInfo> getDisplays();
    DisplayInfo getDisplay(String displayId);
}
