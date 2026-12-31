package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable named collection of interaction rules. */
public final class InteractionProfile {
    private final String id;
    private final String name;
    private final List<InteractionRule> rules;

    public InteractionProfile(String id, String name, List<InteractionRule> rules) {
        if (id == null || id.trim().isEmpty()
                || name == null || name.trim().isEmpty()
                || rules == null) {
            throw new IllegalArgumentException("Profile ID, name and rule list are required.");
        }
        this.id = id;
        this.name = name;
        this.rules = Collections.unmodifiableList(new ArrayList<InteractionRule>(rules));
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<InteractionRule> getRules() {
        return rules;
    }
}
