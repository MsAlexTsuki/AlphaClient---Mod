package com.alpharip.staffmod.detectioncenter.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.alpharip.staffmod.detectioncenter.evidenceautolinker.EvidenceAutoLinkerRecord;
import com.alpharip.staffmod.detectioncenter.timeline.TimelineRecord;

/** Immutable output of the local investigation preparation workflow. */
public final class DetectionCenterInvestigationResult {
    private final String caseId;
    private final List<EvidenceAutoLinkerRecord> evidence;
    private final List<TimelineRecord> timeline;
    private final String replayReference;
    private final boolean screenshotReferenceValid;
    private final double checklistCompletion;
    private final double replayValue;
    private final boolean reviewCanEdit;
    private final boolean reviewCanFinalize;
    private final String csv;

    DetectionCenterInvestigationResult(String caseId, List<EvidenceAutoLinkerRecord> evidence,
            List<TimelineRecord> timeline, String replayReference, boolean screenshotReferenceValid,
            double checklistCompletion, double replayValue, boolean reviewCanEdit,
            boolean reviewCanFinalize, String csv) {
        this.caseId = caseId;
        this.evidence = Collections.unmodifiableList(new ArrayList<EvidenceAutoLinkerRecord>(evidence));
        this.timeline = Collections.unmodifiableList(new ArrayList<TimelineRecord>(timeline));
        this.replayReference = replayReference;
        this.screenshotReferenceValid = screenshotReferenceValid;
        this.checklistCompletion = checklistCompletion;
        this.replayValue = replayValue;
        this.reviewCanEdit = reviewCanEdit;
        this.reviewCanFinalize = reviewCanFinalize;
        this.csv = csv;
    }

    public String getCaseId() { return caseId; }
    public List<EvidenceAutoLinkerRecord> getEvidence() { return evidence; }
    public List<TimelineRecord> getTimeline() { return timeline; }
    public String getReplayReference() { return replayReference; }
    public boolean isScreenshotReferenceValid() { return screenshotReferenceValid; }
    public double getChecklistCompletion() { return checklistCompletion; }
    public double getReplayValue() { return replayValue; }
    public boolean canEditReview() { return reviewCanEdit; }
    public boolean canFinalizeReview() { return reviewCanFinalize; }
    public String getCsv() { return csv; }
}
