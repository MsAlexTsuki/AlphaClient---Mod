package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Applies filters and returns newest-first placement history pages. */
public final class PlacementHistoryService {
    private final PlacementRepository repository;

    public PlacementHistoryService(PlacementRepository repository) {
        if (repository == null) throw new IllegalArgumentException("repository is required");
        this.repository = repository;
    }

    public List<PlacementRecord> query(PlacementFilter filter, int limit) {
        if (limit < 1 || limit > 1000) throw new IllegalArgumentException("limit out of range");
        List<PlacementRecord> found = new ArrayList<PlacementRecord>();
        for (PlacementRecord record : repository.snapshot()) {
            if (matches(record, filter)) found.add(record);
        }
        Collections.sort(found, new Comparator<PlacementRecord>() {
            public int compare(PlacementRecord left, PlacementRecord right) {
                int time = Long.compare(right.getTimestamp(), left.getTimestamp());
                return time == 0 ? right.getEventId().compareTo(left.getEventId()) : time;
            }
        });
        if (found.size() > limit) found = new ArrayList<PlacementRecord>(found.subList(0, limit));
        return Collections.unmodifiableList(found);
    }

    private boolean matches(PlacementRecord record, PlacementFilter filter) {
        if (filter == null) return true;
        if (!filter.playerId.isEmpty() && !filter.playerId.equals(record.getPlayerId())) return false;
        if (!filter.blockId.isEmpty() && !filter.blockId.equals(record.getBlockId())) return false;
        if (!filter.world.isEmpty() && !filter.world.equals(record.getPosition().getWorld())) return false;
        if (filter.dimension != null && filter.dimension.intValue() != record.getPosition().getDimension()) return false;
        if (filter.from != null && record.getTimestamp() < filter.from.longValue()) return false;
        if (filter.to != null && record.getTimestamp() > filter.to.longValue()) return false;
        String searchable = (record.getPlayerName() + " " + record.getBlockId() + " "
                + record.getBlockName() + " " + record.getPosition().key()).toLowerCase();
        return filter.text.isEmpty() || searchable.contains(filter.text);
    }
}
