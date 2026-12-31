package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.List;

/** Storage contract for named window profiles. */
public interface WindowProfileStore {
    void save(WindowProfile profile);
    WindowProfile get(String profileId);
    boolean remove(String profileId);
    List<WindowProfile> all();
}
