package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.List;

/** Coordinates mention rules, detection, cooldowns and bounded alert history. */
public final class ChatMentionAlertService {
    private final MentionRuleRepository rules;
    private final MentionAlertRepository alerts;
    private final MentionDetectionService detection;
    private final MentionAlertIdSequence ids = new MentionAlertIdSequence();
    private ChatMentionAlertSettings settings;

    public ChatMentionAlertService(MentionRuleRepository rules, MentionAlertRepository alerts,
            MentionDetectionService detection, ChatMentionAlertSettings settings) {
        if (rules == null || alerts == null || detection == null)
            throw new IllegalArgumentException("Mention service dependencies are required.");
        List<String> errors = new ChatMentionAlertSettingsValidator().validate(settings);
        if (!errors.isEmpty()) throw new IllegalArgumentException(errors.toString());
        this.rules = rules;
        this.alerts = alerts;
        this.detection = detection;
        this.settings = settings;
        alerts.setCapacity(settings.getMaxAlerts());
    }
    public static ChatMentionAlertService createDefault(ChatMentionAlertSettings settings) {
        List<String> errors = new ChatMentionAlertSettingsValidator().validate(settings);
        if (!errors.isEmpty()) throw new IllegalArgumentException(errors.toString());
        MentionRuleRepository rules = new InMemoryMentionRuleRepository();
        MentionAlertRepository alerts = new InMemoryMentionAlertRepository(settings.getMaxAlerts());
        return new ChatMentionAlertService(rules, alerts,
                new MentionDetectionService(rules, new MentionTokenMatcher(), new MentionCooldownTracker()), settings);
    }
    public synchronized MentionDetectionResponse process(MentionDetectionRequest request) {
        if (request == null) return new MentionDetectionResponse(MentionDetectionStatus.INVALID_INPUT, null, 0, "Request is required.");
        if (!settings.isEnabled()) return new MentionDetectionResponse(MentionDetectionStatus.DISABLED, null, 0, "Mention alerts are disabled.");
        if (request.getText().length() > settings.getMaxMessageLength())
            return new MentionDetectionResponse(MentionDetectionStatus.MESSAGE_TOO_LONG, null, 0, "Message exceeds configured length.");
        MentionDetectionResult result = detection.detect(request,
                settings.isAllowMultipleAlertsPerMessage() ? Integer.MAX_VALUE : 1);
        int created = 0;
        for (MentionMatch match : result.getMatches()) {
            MentionAlert alert = new MentionAlert(ids.next(), request.getTimestamp(), request.getMessageId(),
                    request.getSender(), request.getSource(), match.getRuleId(), match.getToken(),
                    match.getAlertType(), match.getStart(), match.getEnd());
            alerts.add(alert);
            created++;
        }
        return new MentionDetectionResponse(MentionDetectionStatus.PROCESSED, result, created, "Mention detection completed.");
    }
    public synchronized boolean saveRule(MentionRule rule) {
        if (!new MentionRuleValidator().validate(rule).isEmpty()) return false;
        if (rules.find(rule.getId()) == null && rules.list().size() >= settings.getMaxRules()) return false;
        return rules.save(rule);
    }
    public synchronized boolean removeRule(String id) { return rules.remove(id); }
    public synchronized List<MentionRule> rules() { return rules.list(); }
    public synchronized List<MentionAlert> history() { return alerts.list(); }
    public synchronized void clearHistory() { alerts.clear(); }
    public synchronized void clearRules() { rules.clear(); }
    public synchronized void setEnabled(boolean value) {
        settings = new ChatMentionAlertSettings(value, settings.isCaseSensitiveByDefault(),
                settings.isAllowMultipleAlertsPerMessage(), settings.getMaxRules(),
                settings.getMaxAlerts(), settings.getMaxMessageLength());
    }
    public synchronized ChatMentionAlertSettings getSettings() { return settings; }
}