package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Process-local profile store. */
public final class InMemoryWindowProfileStore implements WindowProfileStore {
    private final Map<String, WindowProfile> profiles = new LinkedHashMap<String, WindowProfile>();

    @Override
    public synchronized void save(WindowProfile profile) {
        if (profile == null) {
            throw new IllegalArgumentException("profile is required");
        }
        profiles.put(profile.getId(), profile);
    }

    @Override
    public synchronized WindowProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    @Override
    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    @Override
    public synchronized List<WindowProfile> all() {
        return Collections.unmodifiableList(new ArrayList<WindowProfile>(profiles.values()));
    }
}
