package com.alpharip.staffmod.chatkeywordalerts;

import java.util.List;

/** UI-neutral management boundary for keyword rules and generated alert events. */
public final class ChatKeywordAlertController {
    private final ChatKeywordAlertService service;
    private final ChatKeywordAlertSearchService search = new ChatKeywordAlertSearchService();
    private final ChatKeywordAlertFormatter formatter = new ChatKeywordAlertFormatter();

    public ChatKeywordAlertController(ChatKeywordAlertService service) {
        if (service == null) throw new IllegalArgumentException("Service is required.");
        this.service = service;
    }

    public ChatKeywordAlertResult process(ChatKeywordAlertRequest request) {
        return service.process(request);
    }

    public boolean saveRule(ChatKeywordRule rule) { return service.saveRule(rule); }
    public boolean removeRule(String id) { return service.removeRule(id); }
    public List<ChatKeywordRule> rules() { return service.rules(); }
    public List<ChatKeywordAlert> history() { return service.history(); }

    public List<ChatKeywordAlert> search(ChatKeywordAlertQuery query) {
        return search.search(service.history(), query);
    }

    public String exportHistory(ChatKeywordAlertQuery query, boolean includeTimestamp) {
        return formatter.format(search(query), includeTimestamp);
    }

    public void clearHistory() { service.clearHistory(); }
    public void clearRules() { service.clearRules(); }
    public void setEnabled(boolean enabled) { service.setEnabled(enabled); }

    public ChatKeywordAlertSnapshot snapshot() {
        return new ChatKeywordAlertSnapshot(service.getSettings(),
                service.rules(), service.history());
    }
}