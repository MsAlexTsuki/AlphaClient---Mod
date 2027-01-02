package com.alpharip.staffmod.chattriage;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Synchronized process-local storage for the five built-in lanes. */
public final class InMemoryTriageLaneRepository implements TriageLaneRepository {
    private final Map<TriageLane, TriageLaneDefinition> lanes =
            new EnumMap<TriageLane, TriageLaneDefinition>(TriageLane.class);

    public InMemoryTriageLaneRepository() {
        this(500);
    }

    public InMemoryTriageLaneRepository(int defaultCapacity) {
        if (defaultCapacity < 1) {
            throw new IllegalArgumentException("defaultCapacity");
        }

        for (TriageLane lane : TriageLane.values()) {
            lanes.put(lane, new TriageLaneDefinition(
                    lane, lane.name(), true, defaultCapacity));
        }
    }

    @Override
    public synchronized TriageLaneDefinition get(TriageLane lane) {
        return lanes.get(lane);
    }

    @Override
    public synchronized boolean update(TriageLaneDefinition definition) {
        if (definition == null) {
            return false;
        }

        lanes.put(definition.getLane(), definition);
        return true;
    }

    @Override
    public synchronized List<TriageLaneDefinition> snapshot() {
        return new ArrayList<TriageLaneDefinition>(lanes.values());
    }
}