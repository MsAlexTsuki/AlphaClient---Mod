package com.alpharip.staffmod.detectioncenter.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.Set;

import com.alpharip.staffmod.detectioncenter.reviewmode.DetectionReviewMode;

/** Immutable caller-supplied input for preparing a Detection Center investigation package. */
public final class DetectionCenterInvestigationRequest {
    private final String caseId;
    private final long fromMillis;
    private final long toMillis;
    private final long nowMillis;
    private final List<String> evidenceReferences;
    private final String replayReference;
    private final String screenshotReference;
    private final List<String> checklistSteps;
    private final Set<String> completedSteps;
    private final List<Double> replaySamples;
    private final double replayPosition;
    private final DetectionReviewMode.Mode reviewMode;
    private final boolean reviewerConfirmed;
    private final List<String> redactKeys;

    public DetectionCenterInvestigationRequest(String caseId, long fromMillis, long toMillis,
            long nowMillis, List<String> evidenceReferences, String replayReference,
            String screenshotReference, List<String> checklistSteps, Set<String> completedSteps,
            List<Double> replaySamples, double replayPosition, DetectionReviewMode.Mode reviewMode,
            boolean reviewerConfirmed, List<String> redactKeys) {
        if (caseId == null || caseId.trim().isEmpty()) throw new IllegalArgumentException("caseId is required");
        if (fromMillis < 0L || toMillis < fromMillis || nowMillis < 0L)
            throw new IllegalArgumentException("Investigation timestamps must be non-negative and ordered");
        if (Double.isNaN(replayPosition) || Double.isInfinite(replayPosition))
            throw new IllegalArgumentException("replayPosition must be finite");
        if (reviewMode == null) throw new IllegalArgumentException("reviewMode is required");
        this.caseId = caseId.trim();
        this.fromMillis = fromMillis;
        this.toMillis = toMillis;
        this.nowMillis = nowMillis;
        this.evidenceReferences = immutableList(evidenceReferences);
        this.replayReference = replayReference;
        this.screenshotReference = screenshotReference;
        this.checklistSteps = immutableList(checklistSteps);
        this.completedSteps = Collections.unmodifiableSet(new LinkedHashSet<String>(
                completedSteps == null ? Collections.<String>emptySet() : completedSteps));
        this.replaySamples = immutableFiniteSamples(replaySamples);
        this.replayPosition = replayPosition;
        this.reviewMode = reviewMode;
        this.reviewerConfirmed = reviewerConfirmed;
        this.redactKeys = immutableList(redactKeys);
    }

    private static <T> List<T> immutableList(List<T> values) {
        return Collections.unmodifiableList(new ArrayList<T>(
                values == null ? Collections.<T>emptyList() : values));
    }


    private static List<Double> immutableFiniteSamples(List<Double> values) {
        List<Double> copy = new ArrayList<Double>();
        if (values != null) for (Double value : values) {
            if (value == null || Double.isNaN(value) || Double.isInfinite(value))
                throw new IllegalArgumentException("Replay samples must be finite numbers.");
            copy.add(value);
        }
        return Collections.unmodifiableList(copy);
    }

    public String getCaseId() { return caseId; }
    public long getFromMillis() { return fromMillis; }
    public long getToMillis() { return toMillis; }
    public long getNowMillis() { return nowMillis; }
    public List<String> getEvidenceReferences() { return evidenceReferences; }
    public String getReplayReference() { return replayReference; }
    public String getScreenshotReference() { return screenshotReference; }
    public List<String> getChecklistSteps() { return checklistSteps; }
    public Set<String> getCompletedSteps() { return completedSteps; }
    public List<Double> getReplaySamples() { return replaySamples; }
    public double getReplayPosition() { return replayPosition; }
    public DetectionReviewMode.Mode getReviewMode() { return reviewMode; }
    public boolean isReviewerConfirmed() { return reviewerConfirmed; }
    public List<String> getRedactKeys() { return redactKeys; }
}
