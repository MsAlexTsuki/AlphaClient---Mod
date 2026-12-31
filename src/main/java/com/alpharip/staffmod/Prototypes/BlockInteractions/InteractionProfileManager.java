package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe profile registry with explicit duplicate handling. */
public final class InteractionProfileManager {
    private final Map<String, InteractionProfile> profiles =
            new LinkedHashMap<String, InteractionProfile>();

    public synchronized boolean register(InteractionProfile profile) {
        if (profile == null || profiles.containsKey(profile.getId())) {
            return false;
        }
        profiles.put(profile.getId(), profile);
        return true;
    }

    public synchronized InteractionProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    public synchronized List<InteractionProfile> all() {
        return Collections.unmodifiableList(
                new ArrayList<InteractionProfile>(profiles.values()));
    }
}
