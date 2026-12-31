package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe registry of named, immutable attack restriction profiles. */
public final class AttackRestrictionProfileManager {
    private final Map<String, AttackRestrictionProfile> profiles =
            new LinkedHashMap<String, AttackRestrictionProfile>();

    public synchronized boolean put(AttackRestrictionProfile profile) {
        if (profile == null) {
            return false;
        }
        profiles.put(profile.getId(), profile);
        return true;
    }

    public synchronized AttackRestrictionProfile get(String id) {
        return id == null ? null : profiles.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && profiles.remove(id) != null;
    }

    public synchronized List<AttackRestrictionProfile> list() {
        return Collections.unmodifiableList(
                new ArrayList<AttackRestrictionProfile>(profiles.values()));
    }
}
