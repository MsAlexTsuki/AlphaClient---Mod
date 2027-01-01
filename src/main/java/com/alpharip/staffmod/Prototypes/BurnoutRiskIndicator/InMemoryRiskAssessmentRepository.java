package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/** Process-local assessment history. */
public final class InMemoryRiskAssessmentRepository implements RiskAssessmentRepository {
    private final List<RiskAssessment> values = new ArrayList<RiskAssessment>();

    @Override public synchronized void add(RiskAssessment value) {
        if (value == null) throw new IllegalArgumentException("Assessment is required.");
        values.add(value);
    }

    @Override public synchronized List<RiskAssessment> findBySubject(BurnoutSubject subject) {
        List<RiskAssessment> result = new ArrayList<RiskAssessment>();
        for (RiskAssessment value : values) if (value.getSubject().equals(subject)) result.add(value);
        return Collections.unmodifiableList(result);
    }

    @Override public synchronized List<RiskAssessment> findAll() {
        return Collections.unmodifiableList(new ArrayList<RiskAssessment>(values));
    }

    @Override public synchronized int deleteBefore(long cutoff) {
        int removed = 0;
        Iterator<RiskAssessment> iterator = values.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getAssessedAt() < cutoff) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    @Override public synchronized int deleteBySubject(BurnoutSubject subject) {
        if (subject == null) throw new IllegalArgumentException("Subject is required.");
        int removed = 0;
        Iterator<RiskAssessment> iterator = values.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getSubject().equals(subject)) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }
}
