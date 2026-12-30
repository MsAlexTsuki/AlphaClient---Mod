package com.alpharip.staffmod.detectioncenter.core;

import java.util.ArrayList;
import java.util.List;

import com.alpharip.staffmod.detectioncenter.alertcenter.DetectionAlertCenterModule;
import com.alpharip.staffmod.detectioncenter.alertcomparison.DetectionAlertComparisonModule;
import com.alpharip.staffmod.detectioncenter.alertescalation.DetectionAlertEscalationModule;
import com.alpharip.staffmod.detectioncenter.alerthistory.AlertHistoryRecord;
import com.alpharip.staffmod.detectioncenter.alerthistory.DetectionAlertHistoryModule;
import com.alpharip.staffmod.detectioncenter.alertlevels.DetectionAlertLevels;
import com.alpharip.staffmod.detectioncenter.alertlevels.DetectionAlertLevelsModule;
import com.alpharip.staffmod.detectioncenter.alertrouting.DetectionAlertRoutingModule;
import com.alpharip.staffmod.detectioncenter.alertsuppression.DetectionAlertSuppressionModule;
import com.alpharip.staffmod.detectioncenter.blacklist.DetectionBlacklistModule;
import com.alpharip.staffmod.detectioncenter.cooldown.CooldownRecord;
import com.alpharip.staffmod.detectioncenter.cooldown.DetectionCooldownModule;
import com.alpharip.staffmod.detectioncenter.eventaggregator.DetectionEventAggregatorModule;
import com.alpharip.staffmod.detectioncenter.eventcapture.DetectionEventCaptureModule;
import com.alpharip.staffmod.detectioncenter.eventdeduplicator.DetectionEventDeduplicatorModule;
import com.alpharip.staffmod.detectioncenter.eventdeduplicator.EventDeduplicatorRecord;
import com.alpharip.staffmod.detectioncenter.eventlogger.DetectionEventLoggerModule;
import com.alpharip.staffmod.detectioncenter.ignorelist.DetectionIgnoreListModule;
import com.alpharip.staffmod.detectioncenter.investigationassistant.DetectionInvestigationAssistantModule;
import com.alpharip.staffmod.detectioncenter.timeline.DetectionTimelineModule;
import com.alpharip.staffmod.detectioncenter.whitelist.DetectionWhitelistModule;

/**
 * Coordinates caller-supplied signals through capture, policy, deduplication,
 * cooldown, severity, escalation, suppression, routing, alert history and review events.
 * This is a local prototype workflow; it does not collect game events or punish players.
 */
public final class DetectionCenterWorkflow {
    private final DetectionCenterRegistry registry;
    private final DetectionCenterPrivacyFilter privacy = new DetectionCenterPrivacyFilter();
    private final DetectionEventCaptureModule capture;
    private final DetectionEventDeduplicatorModule deduplicator;
    private final DetectionCooldownModule cooldown;
    private final DetectionBlacklistModule blacklist;
    private final DetectionWhitelistModule whitelist;
    private final DetectionIgnoreListModule ignoreList;
    private final DetectionAlertLevelsModule alertLevels;
    private final DetectionAlertEscalationModule escalation;
    private final DetectionAlertSuppressionModule suppression;
    private final DetectionAlertRoutingModule routing;
    private final DetectionAlertCenterModule alerts;
    private final DetectionAlertHistoryModule history;
    private final DetectionEventAggregatorModule aggregator;
    private final DetectionEventLoggerModule logger;
    private final DetectionTimelineModule timeline;
    private final DetectionInvestigationAssistantModule investigation;

    public DetectionCenterWorkflow(DetectionCenterRegistry registry) {
        if (registry == null) throw new IllegalArgumentException("registry is required");
        this.registry = registry;
        capture = require("DetectionEventCapture", DetectionEventCaptureModule.class);
        deduplicator = require("DetectionEventDeduplicator", DetectionEventDeduplicatorModule.class);
        cooldown = require("DetectionCooldown", DetectionCooldownModule.class);
        blacklist = require("DetectionBlacklist", DetectionBlacklistModule.class);
        whitelist = require("DetectionWhitelist", DetectionWhitelistModule.class);
        ignoreList = require("DetectionIgnoreList", DetectionIgnoreListModule.class);
        alertLevels = require("DetectionAlertLevels", DetectionAlertLevelsModule.class);
        escalation = require("DetectionAlertEscalation", DetectionAlertEscalationModule.class);
        suppression = require("DetectionAlertSuppression", DetectionAlertSuppressionModule.class);
        routing = require("DetectionAlertRouting", DetectionAlertRoutingModule.class);
        alerts = require("DetectionAlertCenter", DetectionAlertCenterModule.class);
        history = require("DetectionAlertHistory", DetectionAlertHistoryModule.class);
        aggregator = require("DetectionEventAggregator", DetectionEventAggregatorModule.class);
        logger = require("DetectionEventLogger", DetectionEventLoggerModule.class);
        timeline = require("DetectionTimeline", DetectionTimelineModule.class);
        investigation = require("DetectionInvestigationAssistant", DetectionInvestigationAssistantModule.class);
    }

    private <T> T require(String id, Class<T> type) {
        DetectionCenterModule module = registry.get(id);
        if (module == null || !type.isInstance(module))
            throw new IllegalStateException("Required Detection Center module is missing or has the wrong type: " + id);
        return type.cast(module);
    }

    public DetectionCenterWorkflowResult processSignal(String signalId, String eventType,
            String identifier, String payload, long timestampMillis, double score,
            DetectionCenterWorkflowPolicy policy) {
        List<String> stages = new ArrayList<String>();
        DetectionCenterWorkflowPolicy actual = policy == null ? new DetectionCenterWorkflowPolicy() : policy;
        if (blank(signalId) || blank(eventType) || blank(identifier) || payload == null
                || timestampMillis < 0L || Double.isNaN(score) || Double.isInfinite(score))
            return result(DetectionCenterWorkflowResult.REJECTED, "Signal fields are invalid.", null, null, null, 0, stages);

        String safeId = privacy.filter(signalId.trim());
        String safeIdentifier = privacy.filter(identifier.trim());
        String safePayload = privacy.filter(payload);
        String workflowPayload = "subject=" + safeIdentifier + "; signal=" + safeId + "; details=" + safePayload;

        if (!capture.getEngine().accepts(eventType, actual.getIncludedEventTypes(), actual.getExcludedEventTypes()))
            return audit(DetectionCenterWorkflowResult.FILTERED, "Event type was excluded by capture policy.",
                    "DetectionEventCapture", "FILTERED", workflowPayload, timestampMillis, stages, null, null, null, 0);
        stages.add("capture-policy");

        if (blacklist.getEngine().matches(safeIdentifier, actual.getBlacklistedIdentifiers()))
            return audit(DetectionCenterWorkflowResult.BLOCKED, "Identifier matched the caller-supplied blacklist.",
                    "DetectionBlacklist", "MATCHED", workflowPayload, timestampMillis, stages, null, null, null, 0);
        stages.add("blacklist-check");

        if (actual.isWhitelistRequired() && !whitelist.getEngine().isTrusted(safeIdentifier, actual.getWhitelistedIdentifiers()))
            return audit(DetectionCenterWorkflowResult.BLOCKED, "Identifier is not present in the required caller-supplied whitelist.",
                    "DetectionWhitelist", "NOT_WHITELISTED", workflowPayload, timestampMillis, stages, null, null, null, 0);
        stages.add("whitelist-check");

        if (ignoreList.getEngine().shouldIgnore(safeIdentifier, actual.getIgnoredIdentifiers()))
            return audit(DetectionCenterWorkflowResult.FILTERED, "Identifier matched the caller-supplied ignore list.",
                    "DetectionIgnoreList", "IGNORED", workflowPayload, timestampMillis, stages, null, null, null, 0);
        stages.add("ignore-list-check");

        String fingerprint = deduplicator.getEngine().fingerprint(eventType, safeIdentifier + "|" + safePayload);
        for (EventDeduplicatorRecord record : deduplicator.getService().snapshot()) {
            if (record != null && fingerprint.equals(record.getPayload()))
                return audit(DetectionCenterWorkflowResult.DUPLICATE, "A matching event fingerprint already exists.",
                        "DetectionEventDeduplicator", "DUPLICATE", fingerprint, timestampMillis, stages,
                        fingerprint, null, null, 0);
        }
        stages.add("deduplication");

        long lastAccepted = lastAcceptedAt(safeIdentifier);
        if (!cooldown.getEngine().isReady(lastAccepted, timestampMillis, actual.getCooldownMillis())) {
            publish("DetectionCooldown", "BLOCKED", safeIdentifier, timestampMillis);
            return audit(DetectionCenterWorkflowResult.COOLDOWN, "The configured cooldown has not elapsed.",
                    "DetectionCooldown", "BLOCKED", safeIdentifier, timestampMillis, stages,
                    fingerprint, null, null, 0);
        }
        stages.add("cooldown");

        int occurrences = countPriorAlerts(eventType, safeIdentifier);
        DetectionAlertLevels scoreLevel = alertLevels.getEngine().fromScore(score);
        String escalationLevel = escalation.getEngine().resolveLevel(occurrences + 1,
                actual.getLowAt(), actual.getMediumAt(), actual.getHighAt(), actual.getCriticalAt());
        String severity = higher(scoreLevel.name(), escalationLevel);
        stages.add("severity-and-escalation");

        if (actual.getSuppressionDurationMillis() > 0L
                && actual.getSuppressionStartedAtMillis() >= 0L
                && suppression.getEngine().isActive(actual.getSuppressionStartedAtMillis(),
                        timestampMillis, actual.getSuppressionDurationMillis())) {
            publish("DetectionAlertSuppression", "SUPPRESSED", safeIdentifier, timestampMillis);
            return audit(DetectionCenterWorkflowResult.SUPPRESSED, "An active suppression window covers this signal.",
                    "DetectionAlertSuppression", "SUPPRESSED", workflowPayload, timestampMillis, stages,
                    fingerprint, severity, null, occurrences + 1);
        }
        stages.add("suppression-check");

        String destination = routing.getEngine().resolve(severity, actual.getDestinations(),
                actual.getFallbackDestination());
        if (blank(destination)) destination = actual.getFallbackDestination();
        stages.add("routing");

        publish("DetectionEventCapture", eventType, workflowPayload, timestampMillis);
        publish("DetectionEventDeduplicator", eventType, fingerprint, timestampMillis);
        publish("DetectionCooldown", "ALLOWED", safeIdentifier, timestampMillis);
        publish("DetectionAlertLevels", severity, Double.toString(score), timestampMillis);
        publish("DetectionAlertEscalation", severity, safeId, timestampMillis);
        publish("DetectionAlertRouting", severity, destination, timestampMillis);
        publish("DetectionAlertCenter", severity, workflowPayload, timestampMillis);
        publish("DetectionAlertHistory", eventType, workflowPayload, timestampMillis);
        publish("DetectionEventAggregator", eventType, "1", timestampMillis);
        publish("DetectionTimeline", "ALERT_CREATED", workflowPayload, timestampMillis);
        publish("DetectionEventLogger", loggerLevel(severity), "Alert " + safeId + " routed to " + destination
                + " at severity " + severity + ".", timestampMillis);
        publish("DetectionInvestigationAssistant", "ALERT_CREATED", workflowPayload, timestampMillis);
        stages.add("feature-records");
        stages.add("shared-event-bus");
        stages.add("workspace-index");

        return result(DetectionCenterWorkflowResult.ALERT_CREATED, "Signal accepted and an alert was created.",
                fingerprint, severity, destination, occurrences + 1, stages);
    }

    private long lastAcceptedAt(String identifier) {
        long latest = Long.MIN_VALUE;
        for (CooldownRecord record : cooldown.getService().snapshot()) {
            if (record != null && "ALLOWED".equalsIgnoreCase(record.getKind())
                    && identifier.equals(record.getPayload()))
                latest = Math.max(latest, record.getTimestampMillis());
        }
        return latest;
    }

    private int countPriorAlerts(String eventType, String identifier) {
        int count = 0;
        String prefix = "subject=" + identifier + ";";
        for (AlertHistoryRecord record : history.getService().snapshot()) {
            if (record != null && eventType.equalsIgnoreCase(record.getKind())
                    && record.getPayload().startsWith(prefix)) count++;
        }
        return count;
    }

    private DetectionCenterWorkflowResult audit(String status, String reason, String sourceModule,
            String sourceType, String sourcePayload, long timestampMillis, List<String> stages,
            String fingerprint, String severity, String destination, int occurrences) {
        publish(sourceModule, sourceType, sourcePayload, timestampMillis);
        publish("DetectionEventLogger", loggerLevelForStatus(status), status + ": " + reason, timestampMillis);
        publish("DetectionTimeline", status, sourcePayload, timestampMillis);
        stages.add("decision-audit");
        stages.add("shared-event-bus");
        stages.add("workspace-index");
        return result(status, reason, fingerprint, severity, destination, occurrences, stages);
    }

    private void publish(String moduleId, String type, String payload, long timestampMillis) {
        DetectionCenterValidationResult result = registry.publish(moduleId, type, payload, timestampMillis);
        if (result == null || !result.isValid())
            throw new IllegalStateException("Detection Center workflow could not publish to " + moduleId
                    + ": " + (result == null ? "no validation result" : result.getMessage()));
    }

    private String higher(String first, String second) {
        int a = severityRank(first), b = severityRank(second);
        return a >= b ? first : second;
    }

    private int severityRank(String value) {
        if ("CRITICAL".equals(value)) return 4;
        if ("HIGH".equals(value)) return 3;
        if ("MEDIUM".equals(value)) return 2;
        if ("LOW".equals(value)) return 1;
        return 0;
    }

    private String loggerLevel(String severity) {
        int rank = severityRank(severity);
        return rank >= 3 ? "ERROR" : rank == 2 ? "WARN" : "INFO";
    }

    private String loggerLevelForStatus(String status) {
        return DetectionCenterWorkflowResult.BLOCKED.equals(status)
                || DetectionCenterWorkflowResult.DUPLICATE.equals(status) ? "WARN" : "INFO";
    }

    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }

    private DetectionCenterWorkflowResult result(String status, String reason, String fingerprint,
            String severity, String destination, int occurrences, List<String> stages) {
        return new DetectionCenterWorkflowResult(status, reason, fingerprint, severity, destination, occurrences, stages);
    }
}
