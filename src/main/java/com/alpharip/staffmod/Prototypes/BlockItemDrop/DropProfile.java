package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DropProfile {
    private final String id;
    private final String name;
    private final List<DropRule> rules;

    public DropProfile(String id, String name, List<DropRule> rules) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Profile id is required");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Profile name is required");
        }
        if (rules == null) {
            throw new IllegalArgumentException("Profile rules are required");
        }

        this.id = id;
        this.name = name;
        this.rules = Collections.unmodifiableList(new ArrayList<DropRule>(rules));
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<DropRule> getRules() {
        return rules;
    }
}
