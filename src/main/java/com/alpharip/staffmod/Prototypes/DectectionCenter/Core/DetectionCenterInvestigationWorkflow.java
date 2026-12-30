package com.alpharip.staffmod.detectioncenter.core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Arrays;

import com.alpharip.staffmod.detectioncenter.evidenceautolinker.DetectionEvidenceAutoLinkerModule;
import com.alpharip.staffmod.detectioncenter.evidenceautolinker.EvidenceAutoLinkerRecord;
import com.alpharip.staffmod.detectioncenter.exporter.DetectionExporterModule;
import com.alpharip.staffmod.detectioncenter.exporter.ExporterRecord;
import com.alpharip.staffmod.detectioncenter.privacyfilter.DetectionPrivacyFilterModule;
import com.alpharip.staffmod.detectioncenter.replaylinker.DetectionReplayLinkerModule;
import com.alpharip.staffmod.detectioncenter.replaysimulator.DetectionReplaySimulatorModule;
import com.alpharip.staffmod.detectioncenter.reviewmode.DetectionReviewModeModule;
import com.alpharip.staffmod.detectioncenter.screenshotcapture.DetectionScreenshotCaptureModule;
import com.alpharip.staffmod.detectioncenter.timeline.DetectionTimelineModule;
import com.alpharip.staffmod.detectioncenter.timeline.TimelineRecord;
import com.alpharip.staffmod.detectioncenter.investigationassistant.DetectionInvestigationAssistantModule;

/**
 * Builds a local investigation view by joining evidence, timeline, replay,
 * screenshot-reference, privacy, export, checklist and review-mode features.
 * It prepares data only; it does not capture screenshots, fetch replay data or write files.
 */
public final class DetectionCenterInvestigationWorkflow {
    private final DetectionCenterRegistry registry;
    private final DetectionEvidenceAutoLinkerModule evidence;
    private final DetectionReplayLinkerModule replayLinks;
    private final DetectionScreenshotCaptureModule screenshots;
    private final DetectionPrivacyFilterModule privacy;
    private final DetectionExporterModule exporter;
    private final DetectionTimelineModule timeline;
    private final DetectionReplaySimulatorModule replaySimulator;
    private final DetectionReviewModeModule review;
    private final DetectionInvestigationAssistantModule assistant;

    public DetectionCenterInvestigationWorkflow(DetectionCenterRegistry registry) {
        if (registry == null) throw new IllegalArgumentException("registry is required");
        this.registry = registry;
        evidence = require("DetectionEvidenceAutoLinker", DetectionEvidenceAutoLinkerModule.class);
        replayLinks = require("DetectionReplayLinker", DetectionReplayLinkerModule.class);
        screenshots = require("DetectionScreenshotCapture", DetectionScreenshotCaptureModule.class);
        privacy = require("DetectionPrivacyFilter", DetectionPrivacyFilterModule.class);
        exporter = require("DetectionExporter", DetectionExporterModule.class);
        timeline = require("DetectionTimeline", DetectionTimelineModule.class);
        replaySimulator = require("DetectionReplaySimulator", DetectionReplaySimulatorModule.class);
        review = require("DetectionReviewMode", DetectionReviewModeModule.class);
        assistant = require("DetectionInvestigationAssistant", DetectionInvestigationAssistantModule.class);
    }

    private <T> T require(String id, Class<T> type) {
        DetectionCenterModule module = registry.get(id);
        if (module == null || !type.isInstance(module))
            throw new IllegalStateException("Required Detection Center module is missing or has the wrong type: " + id);
        return type.cast(module);
    }

    public DetectionCenterInvestigationResult prepare(DetectionCenterInvestigationRequest request) {
        if (request == null) throw new IllegalArgumentException("request is required");
        String caseId = request.getCaseId();

        for (String reference : request.getEvidenceReferences()) {
            if (reference != null && !reference.trim().isEmpty())
                publish("DetectionEvidenceAutoLinker", "EVIDENCE", "case=" + caseId + ";reference=" + reference.trim(), request.getNowMillis());
        }
        if (request.getReplayReference() != null && !request.getReplayReference().trim().isEmpty())
            publish("DetectionReplayLinker", caseId, request.getReplayReference().trim(), request.getNowMillis());

        Map<String, String> replayMap = new LinkedHashMap<String, String>();
        for (com.alpharip.staffmod.detectioncenter.replaylinker.ReplayLinkerRecord record
                : replayLinks.getService().snapshot()) {
            if (record != null) replayMap.put(record.getKind(), record.getPayload());
        }
        String replayReference = replayLinks.getEngine().resolve(replayMap, caseId);

        boolean screenshotValid = screenshots.getEngine().isValidReference(request.getScreenshotReference());
        if (screenshotValid)
            publish("DetectionScreenshotCapture", caseId, request.getScreenshotReference().trim(), request.getNowMillis());

        List<EvidenceAutoLinkerRecord> candidates = evidence.getEngine().candidates(
                evidence.getService().snapshot(), caseId, request.getFromMillis(), request.getToMillis());
        List<TimelineRecord> timelineEntries = timeline.getEngine().between(
                timeline.getService().snapshot(), request.getFromMillis(), request.getToMillis());

        List<String> redactKeys = request.getRedactKeys().isEmpty()
                ? Arrays.asList("token", "password", "secret", "authorization") : request.getRedactKeys();
        List<ExporterRecord> exportRecords = new ArrayList<ExporterRecord>();
        for (EvidenceAutoLinkerRecord record : candidates) {
            String safePayload = privacy.getEngine().redactKeys(record.getPayload(), redactKeys);
            exportRecords.add(new ExporterRecord(record.getId(), record.getKind(),
                    record.getTimestampMillis(), safePayload));
        }
        String csv = exporter.getEngine().toCsv(exportRecords);

        double progress = assistant.getEngine().completionRatio(
                request.getChecklistSteps(), request.getCompletedSteps());
        double replayValue = replaySimulator.getEngine().interpolate(
                request.getReplaySamples(), request.getReplayPosition());
        boolean canEdit = review.getEngine().canEdit(request.getReviewMode());
        boolean canFinalize = review.getEngine().canFinalize(
                request.getReviewMode(), request.isReviewerConfirmed());

        publish("DetectionExporter", "CSV_PREPARED", caseId + ";rows=" + exportRecords.size(), request.getNowMillis());
        publish("DetectionReviewMode", "REVIEW_DECISION",
                request.getReviewMode().name() + ";canEdit=" + canEdit + ";canFinalize=" + canFinalize,
                request.getNowMillis());
        publish("DetectionInvestigationAssistant", "WORKFLOW_PREPARED",
                caseId + ";progress=" + progress + ";evidence=" + candidates.size(), request.getNowMillis());
        publish("DetectionTimeline", "INVESTIGATION_PREPARED",
                caseId + ";evidence=" + candidates.size() + ";timeline=" + timelineEntries.size(),
                request.getNowMillis());

        return new DetectionCenterInvestigationResult(caseId, candidates, timelineEntries,
                replayReference, screenshotValid, progress, replayValue, canEdit, canFinalize, csv);
    }

    private void publish(String moduleId, String type, String payload, long timestampMillis) {
        DetectionCenterValidationResult result = registry.publish(moduleId, type, payload, timestampMillis);
        if (result == null || !result.isValid())
            throw new IllegalStateException("Investigation workflow could not publish to " + moduleId
                    + ": " + (result == null ? "no validation result" : result.getMessage()));
    }
}
