package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe registry of named block-break profiles. */
public final class BlockBreakProfileManager {
    private final Map<String, BlockBreakProfile> profiles =
            new LinkedHashMap<String, BlockBreakProfile>();

    public synchronized boolean put(BlockBreakProfile profile) {
        if (profile == null || profile.id == null || profile.id.trim().isEmpty()) {
            return false;
        }
        profiles.put(profile.id, profile);
        return true;
    }

    public synchronized BlockBreakProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    public synchronized List<BlockBreakProfile> list() {
        return Collections.unmodifiableList(
                new ArrayList<BlockBreakProfile>(profiles.values()));
    }
}
