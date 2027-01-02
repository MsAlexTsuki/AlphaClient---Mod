package com.alpharip.staffmod.chathistory;

import java.util.List;

/** UI-neutral operations for a future history screen or command adapter. */
public final class ChatHistoryController {
    private final ChatHistoryService service;
    private final ChatHistoryExportFormatter exportFormatter;

    public ChatHistoryController(ChatHistoryService service) {
        if (service == null) throw new IllegalArgumentException("Service must not be null.");
        this.service = service;
        this.exportFormatter = new ChatHistoryExportFormatter();
    }

    public ChatHistoryResult capture(String text, String source) { return service.capture(text, source, System.currentTimeMillis()); }
    public List<ChatHistoryMatch> search(ChatHistoryQuery query) { return service.search(query); }
    public List<ChatHistoryEntry> list(ChatHistorySortOrder order) { return service.list(order); }
    public ChatHistorySelection select(long id) { return service.select(id); }
    public ChatHistoryResult pin(long id, boolean pinned) { return service.pin(id, pinned); }
    public ChatHistoryResult remove(long id) { return service.remove(id); }
    public ChatHistoryResult clear() { return service.clear(); }
    public ChatHistorySnapshot snapshot() { return service.snapshot(); }
    public ChatHistoryStatistics statistics() { return service.statistics(); }
    public String export(List<ChatHistoryEntry> entries, boolean source, boolean timestamp) {
        return exportFormatter.format(entries, source, timestamp);
    }
}