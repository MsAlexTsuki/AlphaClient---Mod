package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Aggregates agreement statistics without ranking individual staff members. */
public final class CalibrationAgreementAnalyzer {
    public CalibrationAgreementSummary analyze(List<CalibrationAssessment> assessments) {
        if (assessments == null) throw new IllegalArgumentException("assessments required");
        List<Double> values = new ArrayList<Double>();
        int invalid = 0;
        for (CalibrationAssessment a : assessments) {
            if (a != null && a.isValid()) values.add(a.getAgreementPercent()); else invalid++;
        }
        if (values.isEmpty()) return new CalibrationAgreementSummary(0, invalid, 0.0D, 0.0D, 0.0D);
        Collections.sort(values);
        double total = 0.0D;
        for (Double value : values) total += value;
        int middle = values.size() / 2;
        double median = values.size() % 2 == 0 ? (values.get(middle - 1) + values.get(middle)) / 2.0D : values.get(middle);
        return new CalibrationAgreementSummary(values.size(), invalid, total / values.size(), median, values.get(0));
    }
}