package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe profile registry with duplicate-ID protection. */
public final class ContainerAccessProfileManager {
    private final Map<String, ContainerAccessProfile> profiles =
            new LinkedHashMap<String, ContainerAccessProfile>();

    public synchronized boolean register(ContainerAccessProfile profile) {
        if (profile == null || profile.getId() == null || profile.getId().trim().isEmpty()
                || profiles.containsKey(profile.getId())) {
            return false;
        }
        profiles.put(profile.getId(), profile);
        return true;
    }

    public synchronized ContainerAccessProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    public synchronized List<ContainerAccessProfile> all() {
        return Collections.unmodifiableList(
                new ArrayList<ContainerAccessProfile>(profiles.values()));
    }
}
