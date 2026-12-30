package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Selects values from an immutable snapshot without changing its source. */
public final class MovementBaselineFilter {
    public List<Double> filter(MovementBaselineSnapshot snapshot, MovementBaselineQuery query) {
        List<Double> selected = new ArrayList<Double>();
        if (snapshot == null || query == null) {
            return Collections.unmodifiableList(selected);
        }
        for (Double boxed : snapshot.getObservations()) {
            if (boxed == null) { continue; }
            double value = boxed.doubleValue();
            if (query.getMinimum() != null && value < query.getMinimum().doubleValue()) { continue; }
            if (query.getMaximum() != null && value > query.getMaximum().doubleValue()) { continue; }
            MovementBaselineQuery.Sign sign = query.getSign();
            if (sign == MovementBaselineQuery.Sign.NEGATIVE && !(value < 0.0D)) { continue; }
            if (sign == MovementBaselineQuery.Sign.ZERO && value != 0.0D) { continue; }
            if (sign == MovementBaselineQuery.Sign.POSITIVE && !(value > 0.0D)) { continue; }
            selected.add(boxed);
        }
        return Collections.unmodifiableList(selected);
    }
}
