package com.alpharip.staffmod.chathistorysearch;

import java.util.Collections;
import java.util.List;

/** UI-neutral advanced search, saved-query and recent-query controller. */
public final class ChatHistorySearchController {
    private final ChatHistorySearchService service = new ChatHistorySearchService();
    private final ChatSearchQueryParser parser = new ChatSearchQueryParser();
    private final ChatSavedSearchRepository saved;
    private final ChatSearchHistory history = new ChatSearchHistory(50);
    private ChatSearchSettings settings;

    public ChatHistorySearchController(ChatSavedSearchRepository repository, ChatSearchSettings settings) {
        if (repository == null || settings == null
                || !new ChatSearchSettingsValidator().validate(settings).isEmpty()) {
            throw new IllegalArgumentException("A valid repository and settings are required.");
        }
        this.saved = repository;
        this.settings = settings;
    }

    public synchronized ChatSearchResult search(List<ChatSearchEntry> entries, String expression) {
        if (expression == null || expression.length() > settings.getMaxQuery()) {
            return failure(ChatSearchStatus.INVALID_QUERY, "Query is empty or too long.");
        }
        try {
            ChatSearchQuery query = parser.parse(expression, settings.isCaseSensitive(), settings.getMaxResults());
            return execute(entries, query, expression);
        } catch (IllegalArgumentException ex) {
            return failure(ChatSearchStatus.INVALID_QUERY, ex.getMessage());
        }
    }

    /** Executes a caller-built query, including explicit timestamp and pinned-only filters. */
    public synchronized ChatSearchResult search(List<ChatSearchEntry> entries, ChatSearchQuery query) {
        if (query == null) return failure(ChatSearchStatus.INVALID_INPUT, "Query is required.");
        return execute(entries, query, null);
    }

    private ChatSearchResult execute(List<ChatSearchEntry> entries, ChatSearchQuery query, String historyValue) {
        if (query.getTerms().size() > settings.getMaxTerms()
                || query.getLimit() > settings.getMaxResults()) {
            return failure(ChatSearchStatus.LIMIT_REACHED, "Configured search limits were exceeded.");
        }
        ChatSearchResult result = service.search(entries, query, settings);
        if (result.isSuccessful() && historyValue != null) history.add(historyValue);
        return result;
    }

    public synchronized boolean save(String id, String name, String query, long timestamp) {
        if (query == null || query.length() > settings.getMaxQuery()
                || saved.snapshot().size() >= settings.getMaxSaved() && saved.find(id) == null) return false;
        try {
            ChatSearchQuery parsed = parser.parse(query, settings.isCaseSensitive(), settings.getMaxResults());
            if (parsed.getTerms().size() > settings.getMaxTerms()) return false;
            return saved.save(new ChatSavedSearch(id, name, query, timestamp));
        } catch (RuntimeException ex) {
            return false;
        }
    }

    public synchronized boolean removeSaved(String id) { return saved.remove(id); }
    public synchronized List<ChatSavedSearch> saved() { return saved.snapshot(); }
    public synchronized List<String> recent() { return history.newestFirst(); }
    public synchronized ChatSearchSnapshot snapshot() { return new ChatSearchSnapshot(settings, saved.snapshot()); }
    public synchronized void setEnabled(boolean enabled) { settings = settings.withEnabled(enabled); }

    private ChatSearchResult failure(ChatSearchStatus status, String message) {
        return new ChatSearchResult(status, message, Collections.<ChatSearchMatch>emptyList(), 0);
    }
}