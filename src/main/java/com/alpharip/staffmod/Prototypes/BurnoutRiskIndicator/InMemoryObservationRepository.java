package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/** Synchronized process-local observation storage for prototype use only. */
public final class InMemoryObservationRepository implements ObservationRepository {
    private final List<BurnoutObservation> values = new ArrayList<BurnoutObservation>();

    @Override public synchronized boolean add(BurnoutObservation observation) {
        if (observation == null) throw new IllegalArgumentException("Observation is required.");
        for (BurnoutObservation existing : values) {
            if (existing.getId().equals(observation.getId())) return false;
        }
        values.add(observation);
        return true;
    }

    @Override public synchronized List<BurnoutObservation> findBySubject(BurnoutSubject subject) {
        List<BurnoutObservation> result = new ArrayList<BurnoutObservation>();
        for (BurnoutObservation value : values) {
            if (value.getSubject().equals(subject)) result.add(value);
        }
        return Collections.unmodifiableList(result);
    }

    @Override public synchronized List<BurnoutObservation> findAll() {
        return Collections.unmodifiableList(new ArrayList<BurnoutObservation>(values));
    }

    @Override public synchronized int deleteBefore(long cutoff) {
        int removed = 0;
        Iterator<BurnoutObservation> iterator = values.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getObservedAt() < cutoff) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    @Override public synchronized int deleteBySubject(BurnoutSubject subject) {
        if (subject == null) throw new IllegalArgumentException("Subject is required.");
        int removed = 0;
        Iterator<BurnoutObservation> iterator = values.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getSubject().equals(subject)) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }
}
