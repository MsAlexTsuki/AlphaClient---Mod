package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Optional conjunctive filters for staff history queries. */
public final class PlacementFilter {
    public final String playerId, blockId, world, text;
    public final Integer dimension;
    public final Long from, to;

    public PlacementFilter(String playerId, String blockId, String world, Integer dimension,
            Long from, Long to, String text) {
        if ((from != null && from < 0) || (to != null && to < 0)
                || (from != null && to != null && from > to)) {
            throw new IllegalArgumentException("Invalid time range.");
        }
        this.playerId = clean(playerId);
        this.blockId = clean(blockId);
        this.world = clean(world);
        this.dimension = dimension;
        this.from = from;
        this.to = to;
        this.text = clean(text).toLowerCase();
    }
    private static String clean(String value) { return value == null ? "" : value.trim(); }
}
