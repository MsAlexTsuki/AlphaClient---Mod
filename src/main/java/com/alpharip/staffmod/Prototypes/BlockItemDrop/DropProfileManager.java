package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class DropProfileManager {
    private final Map<String, DropProfile> profiles = new LinkedHashMap<String, DropProfile>();

    public synchronized void register(DropProfile profile) {
        if (profile == null) {
            throw new IllegalArgumentException("Profile is required");
        }
        profiles.put(profile.getId(), profile);
    }

    public synchronized DropProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    public synchronized List<DropProfile> all() {
        return Collections.unmodifiableList(new ArrayList<DropProfile>(profiles.values()));
    }
}
