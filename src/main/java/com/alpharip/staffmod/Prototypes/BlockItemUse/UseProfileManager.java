package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Validated in-memory profile registry. */
public final class UseProfileManager {
    private final Map<String, UseProfile> profiles = new LinkedHashMap<String, UseProfile>();
    private final UseProfileValidator validator = new UseProfileValidator();

    public synchronized boolean register(UseProfile profile) {
        if (!validator.validate(profile).isEmpty() || profiles.containsKey(profile.getId())) {
            return false;
        }
        profiles.put(profile.getId(), profile);
        return true;
    }

    public synchronized UseProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    public synchronized List<UseProfile> all() {
        return Collections.unmodifiableList(new ArrayList<UseProfile>(profiles.values()));
    }
}
