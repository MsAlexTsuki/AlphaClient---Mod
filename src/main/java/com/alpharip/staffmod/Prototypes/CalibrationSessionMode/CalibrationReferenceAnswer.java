package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Hidden answer key used only when a submission is assessed. */
public final class CalibrationReferenceAnswer {
    private final Map<String, Integer> scores;
    private final String explanation;
    public CalibrationReferenceAnswer(Map<String, Integer> scores, String explanation) {
        if (scores == null || scores.isEmpty()) throw new IllegalArgumentException("Reference scores required");
        this.scores = Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(scores));
        this.explanation = explanation == null ? "" : explanation.trim();
    }
    public Map<String, Integer> getCriterionScores() { return scores; }
    public String getExplanation() { return explanation; }
}