package com.alpharip.staffmod.chatsearch;

public final class ChatSearchController {
    private final ChatSearchService service;

    public ChatSearchController(ChatSearchService service) {
        if (service == null) throw new IllegalArgumentException("service is required");
        this.service = service;
    }

    public boolean add(ChatSearchEntry entry) { return service.add(entry); }
    public boolean remove(long id) { return service.remove(id); }
    public void clear() { service.clear(); }
    public ChatSearchResult search(String query) { return service.search(query); }
    public ChatSearchSnapshot snapshot() { return service.snapshot(); }
    public ChatSearchStatistics getLastStatistics() { return service.getLastStatistics(); }
}