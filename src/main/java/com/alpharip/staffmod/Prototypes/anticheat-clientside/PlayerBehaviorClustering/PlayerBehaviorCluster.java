package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable grouping of players with a shared behavioral feature profile. */
public final class PlayerBehaviorCluster {
    private final String id;
    private final List<String> members;

    public PlayerBehaviorCluster(String id, List<String> members) {
        this.id = id;
        this.members = Collections.unmodifiableList(new ArrayList<String>(members));
    }

    public String getId() { return id; }
    public List<String> getMembers() { return members; }
}
