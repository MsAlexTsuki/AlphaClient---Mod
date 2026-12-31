package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe profile registry with duplicate-ID protection. */
public final class DropProfileManager {
    private final Map<String, DropProfile> profiles =
            new LinkedHashMap<String, DropProfile>();

    public synchronized boolean register(DropProfile profile) {
        if (profile == null || profiles.containsKey(profile.getId())) {
            return false;
        }
        profiles.put(profile.getId(), profile);
        return true;
    }

    public synchronized DropProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    public synchronized List<DropProfile> all() {
        return Collections.unmodifiableList(
                new ArrayList<DropProfile>(profiles.values()));
    }
}
