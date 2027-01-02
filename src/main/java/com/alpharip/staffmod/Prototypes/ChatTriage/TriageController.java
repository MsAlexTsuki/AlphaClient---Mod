package com.alpharip.staffmod.chattriage;

import java.util.List;

/** UI-neutral access point for ChatTriage operations. */
public final class TriageController {
    private final TriageService service;
    private final TriageRuleValidator ruleValidator;

    public TriageController(TriageService service) {
        if (service == null) {
            throw new IllegalArgumentException("service");
        }

        this.service = service;
        this.ruleValidator = new TriageRuleValidator();
    }

    public TriageRouteResult route(
            String id,
            String text,
            String sender,
            String source,
            long timestamp,
            boolean activeLane) {
        return service.route(id, text, sender, source, timestamp, activeLane);
    }

    public boolean addRule(TriageRule rule) {
        return service.addRule(rule);
    }

    public TriageRuleValidation validateRule(TriageRule rule) {
        return ruleValidator.validate(rule);
    }

    public boolean removeRule(String id) {
        return service.removeRule(id);
    }

    public boolean updateLane(TriageLaneDefinition definition) {
        return service.updateLane(definition);
    }

    public void updateSettings(TriageSettings settings) {
        service.setSettings(settings);
    }

    public TriageSettings getSettings() {
        return service.getSettings();
    }

    public List<TriageMessage> getMessages(TriageLane lane) {
        return service.getMessages(lane);
    }

    public List<TriageSearchMatch> search(TriageSearchQuery query) {
        return service.search(query);
    }

    public void markRead(TriageLane lane) {
        service.markRead(lane);
    }

    public int getUnread(TriageLane lane) {
        return service.getUnread(lane);
    }

    public TriageKillGroup recordKill(TriageKillEvent event) {
        return service.recordKill(event);
    }

    public TriageSnapshot snapshot() {
        return service.snapshot();
    }

    public TriageStatistics statistics() {
        return service.statistics();
    }

    public TriageSettingsValidation validate(TriageSettings settings) {
        return new TriageSettingsValidator().validate(settings);
    }

    public void clear() {
        service.clear();
    }
}