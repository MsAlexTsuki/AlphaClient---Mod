package com.alpharip.staffmod.chatmentionalerts;

import java.util.List;

/** UI-neutral operations for mention rules, processing, history search and export. */
public final class ChatMentionAlertController {
    private final ChatMentionAlertService service;
    private final MentionAlertSearchService search = new MentionAlertSearchService();
    private final MentionAlertFormatter formatter = new MentionAlertFormatter();
    public ChatMentionAlertController(ChatMentionAlertService service) {
        if (service == null) throw new IllegalArgumentException("Service is required.");
        this.service = service;
    }
    public MentionDetectionResponse process(MentionDetectionRequest request) { return service.process(request); }
    public boolean saveRule(MentionRule rule) { return service.saveRule(rule); }
    public boolean removeRule(String id) { return service.removeRule(id); }
    public List<MentionRule> rules() { return service.rules(); }
    public List<MentionAlert> history() { return service.history(); }
    public List<MentionAlert> search(MentionAlertSearchQuery query) { return search.search(history(), query); }
    public String export(MentionAlertSearchQuery query, boolean includeTimestamp) {
        return formatter.format(search(query), includeTimestamp);
    }
    public void clearHistory() { service.clearHistory(); }
    public void clearRules() { service.clearRules(); }
    public void setEnabled(boolean enabled) { service.setEnabled(enabled); }
    public ChatMentionAlertSnapshot snapshot() {
        return new ChatMentionAlertSnapshot(service.getSettings(), service.rules(), service.history());
    }
}