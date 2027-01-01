package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Applies time/type filters without exposing repository collections. */
public final class ObservationQueryService {
    private final ObservationRepository repository;

    public ObservationQueryService(ObservationRepository repository) {
        if (repository == null) throw new IllegalArgumentException("Repository is required.");
        this.repository = repository;
    }

    public List<BurnoutObservation> query(BurnoutSubject subject, ObservationQuery query) {
        List<BurnoutObservation> result = new ArrayList<BurnoutObservation>();
        for (BurnoutObservation value : repository.findBySubject(subject)) {
            if (value.getObservedAt() < query.getFrom() || value.getObservedAt() > query.getTo()) continue;
            if (query.getType() != null && value.getType() != query.getType()) continue;
            result.add(value);
        }
        Collections.sort(result, (left, right) -> Long.compare(left.getObservedAt(), right.getObservedAt()));
        return Collections.unmodifiableList(result);
    }
}
