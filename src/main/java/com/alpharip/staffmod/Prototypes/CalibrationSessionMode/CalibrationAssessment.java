package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable per-submission comparison with the reference answer. */
public final class CalibrationAssessment {
    private final String participantId, sampleId, message;
    private final boolean valid;
    private final double agreement;
    private final Map<String, Integer> deviations;
    private CalibrationAssessment(String p, String s, boolean valid, double agreement, Map<String, Integer> deviations, String message) {
        this.participantId = p; this.sampleId = s; this.valid = valid; this.agreement = agreement;
        this.deviations = Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(deviations)); this.message = message;
    }
    public static CalibrationAssessment valid(String p, String s, double score, Map<String, Integer> deviations) {
        return new CalibrationAssessment(p, s, true, score, deviations, "");
    }
    public static CalibrationAssessment invalid(String p, String s, String message) {
        return new CalibrationAssessment(p, s, false, 0.0D, Collections.<String, Integer>emptyMap(), message);
    }
    public String getParticipantId() { return participantId; }
    public String getSampleId() { return sampleId; }
    public boolean isValid() { return valid; }
    public double getAgreementPercent() { return agreement; }
    public Map<String, Integer> getDeviations() { return deviations; }
    public String getMessage() { return message; }
}