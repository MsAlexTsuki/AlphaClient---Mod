package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/** Process-local check-in storage with duplicate ID rejection. */
public final class InMemoryCheckInRepository implements CheckInRepository {
    private final List<WellbeingCheckIn> values = new ArrayList<WellbeingCheckIn>();

    @Override public synchronized boolean add(WellbeingCheckIn value) {
        if (value == null) throw new IllegalArgumentException("Check-in is required.");
        for (WellbeingCheckIn existing : values) if (existing.getId().equals(value.getId())) return false;
        values.add(value);
        return true;
    }

    @Override public synchronized List<WellbeingCheckIn> findBySubject(BurnoutSubject subject) {
        List<WellbeingCheckIn> result = new ArrayList<WellbeingCheckIn>();
        for (WellbeingCheckIn value : values) if (value.getSubject().equals(subject)) result.add(value);
        return Collections.unmodifiableList(result);
    }

    @Override public synchronized int deleteBefore(long cutoff) {
        int removed = 0;
        Iterator<WellbeingCheckIn> iterator = values.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getCreatedAt() < cutoff) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    @Override public synchronized int deleteBySubject(BurnoutSubject subject) {
        if (subject == null) throw new IllegalArgumentException("Subject is required.");
        int removed = 0;
        Iterator<WellbeingCheckIn> iterator = values.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getSubject().equals(subject)) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }
}
