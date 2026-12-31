package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Immutable player identity supplied by a trusted adapter. */
public final class PlacementActor {
    private final String id;
    private final String name;

    public PlacementActor(String id, String name) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("player id required");
        this.id = id.trim();
        this.name = name == null ? this.id : name.trim();
    }
    public String getId() { return id; }
    public String getName() { return name; }
}
