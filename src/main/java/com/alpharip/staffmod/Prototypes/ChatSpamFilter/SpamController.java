package com.alpharip.staffmod.chatspamfilter;

import java.util.List;

public final class SpamController {
    private final SpamService service;
    public SpamController(SpamService service) {
        if (service == null) throw new IllegalArgumentException("service is required");
        this.service = service;
    }
    public SpamDecision process(SpamRequest request) { return service.process(request); }
    public void setEnabled(boolean enabled) { service.setEnabled(enabled); }
    public boolean isEnabled() { return service.isEnabled(); }
    public void saveRule(SpamRule rule) { service.saveRule(rule); }
    public boolean removeRule(SpamCategory category) { return service.removeRule(category); }
    public List<SpamHistoryEntry> searchHistory(SpamHistoryQuery query) { return service.searchHistory(query); }
    public void clearHistory() { service.clearHistory(); }
    public void clearPlayer(String playerId) { service.clearPlayer(playerId); }
    public SpamSnapshot snapshot() { return service.snapshot(); }
}