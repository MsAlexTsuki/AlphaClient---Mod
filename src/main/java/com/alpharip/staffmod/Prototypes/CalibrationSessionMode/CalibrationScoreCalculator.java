package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.LinkedHashMap;
import java.util.Map;

/** Calculates weighted agreement with a reference answer. */
public final class CalibrationScoreCalculator {
    public CalibrationAssessment assess(CalibrationSubmission submission, CalibrationReferenceAnswer reference, CalibrationRubric rubric) {
        if (submission == null || reference == null || rubric == null) throw new IllegalArgumentException("Assessment inputs required");
        double deviation = 0.0D, maximumDeviation = 0.0D;
        Map<String, Integer> differences = new LinkedHashMap<String, Integer>();
        for (CalibrationCriterion criterion : rubric.getCriteria()) {
            Integer actual = submission.getCriterionScores().get(criterion.getCriterionId());
            Integer expected = reference.getCriterionScores().get(criterion.getCriterionId());
            if (actual == null || expected == null || !criterion.accepts(actual) || !criterion.accepts(expected))
                return CalibrationAssessment.invalid(submission.getParticipantId(), submission.getSampleId(), "Missing or out-of-range criterion score.");
            int difference = Math.abs(actual - expected);
            differences.put(criterion.getCriterionId(), difference);
            deviation += difference * criterion.getWeight();
            maximumDeviation += (criterion.getMaximumScore() - criterion.getMinimumScore()) * criterion.getWeight();
        }
        if (submission.getCriterionScores().size() != rubric.getCriteria().size() ||
                reference.getCriterionScores().size() != rubric.getCriteria().size())
            return CalibrationAssessment.invalid(submission.getParticipantId(), submission.getSampleId(), "Unknown or missing criterion.");
        double agreement = maximumDeviation == 0.0D ? 100.0D : Math.max(0.0D, 100.0D * (1.0D - deviation / maximumDeviation));
        return CalibrationAssessment.valid(submission.getParticipantId(), submission.getSampleId(), agreement, differences);
    }
}