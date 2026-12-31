package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Normalized identity and group facts for one interaction actor. */
public final class InteractionActor {
    private final String id;
    private final String name;
    private final Set<String> groups;

    public InteractionActor(String id, String name, Set<String> groups) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Actor ID is required.");
        }
        this.id = id.trim();
        this.name = name == null || name.trim().isEmpty() ? this.id : name.trim();

        Set<String> normalizedGroups = new LinkedHashSet<String>();
        if (groups != null) {
            for (String group : groups) {
                if (group != null && !group.trim().isEmpty()) {
                    normalizedGroups.add(group.trim());
                }
            }
        }
        this.groups = Collections.unmodifiableSet(normalizedGroups);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<String> getGroups() {
        return groups;
    }
}
