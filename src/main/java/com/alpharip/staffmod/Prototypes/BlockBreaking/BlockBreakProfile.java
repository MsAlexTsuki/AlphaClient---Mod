package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Named immutable collection of block-break rules. */
public final class BlockBreakProfile {
    public final String id;
    public final String name;
    public final List<BlockBreakRule> rules;

    public BlockBreakProfile(String id, String name, List<BlockBreakRule> rules) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Profile ID is required.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Profile name is required.");
        }
        if (rules == null) {
            throw new IllegalArgumentException("Profile rule list is required.");
        }

        this.id = id;
        this.name = name;
        this.rules = Collections.unmodifiableList(new ArrayList<BlockBreakRule>(rules));
    }
}
