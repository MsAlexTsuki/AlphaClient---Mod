package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable per-sample criterion scores submitted by one participant. */
public final class CalibrationSubmission {
    private final String participantId, sampleId, rationale;
    private final Map<String, Integer> scores;
    private final long submittedAt;
    public CalibrationSubmission(String participantId, String sampleId, Map<String, Integer> scores, String rationale, long submittedAt) {
        if (participantId == null || participantId.trim().isEmpty() || sampleId == null || sampleId.trim().isEmpty() ||
                scores == null || scores.isEmpty() || submittedAt < 0L) throw new IllegalArgumentException("Invalid submission fields");
        Map<String, Integer> copy = new LinkedHashMap<String, Integer>();
        for (Map.Entry<String, Integer> e : scores.entrySet()) {
            if (e.getKey() == null || e.getKey().trim().isEmpty() || e.getValue() == null)
                throw new IllegalArgumentException("Score keys and values are required");
            copy.put(e.getKey().trim(), e.getValue());
        }
        this.participantId = participantId.trim(); this.sampleId = sampleId.trim();
        this.scores = Collections.unmodifiableMap(copy); this.rationale = rationale == null ? "" : rationale.trim();
        this.submittedAt = submittedAt;
    }
    public String getParticipantId() { return participantId; }
    public String getSampleId() { return sampleId; }
    public Map<String, Integer> getCriterionScores() { return scores; }
    public String getRationale() { return rationale; }
    public long getSubmittedAt() { return submittedAt; }
}