package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

import java.util.List;

/** Validates observations, creates records and stores accepted placements. */
public final class PlacementLogService {
    private final PlacementRepository repository;
    private final PlacementValidator validator;
    private boolean enabled;

    public PlacementLogService(PlacementRepository repository, PlacementValidator validator, boolean enabled) {
        if (repository == null || validator == null) throw new IllegalArgumentException("dependencies required");
        this.repository = repository;
        this.validator = validator;
        this.enabled = enabled;
    }
    public synchronized void setEnabled(boolean enabled) { this.enabled = enabled; }
    public synchronized PlacementRecord record(PlacementObservation observation) {
        if (!enabled) return null;
        List<String> errors = validator.validate(observation);
        if (!errors.isEmpty()) throw new IllegalArgumentException(errors.get(0));
        PlacementRecord record = new PlacementRecord(observation.eventId, observation.actor.getId(),
                observation.actor.getName(), observation.blockId, observation.blockName,
                observation.metadata, observation.position, observation.timestamp, observation.source);
        return repository.append(record) ? record : null;
    }
}
