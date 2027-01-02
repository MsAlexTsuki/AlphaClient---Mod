package com.alpharip.staffmod.chatsearch;

import java.util.ArrayList;
import java.util.List;

public final class ChatSearchService {
    private final ChatSearchRepository repository;
    private final ChatSearchSettings settings;
    private final ChatSearchQueryParser parser = new ChatSearchQueryParser();
    private final ChatSearchMatcher matcher = new ChatSearchMatcher();
    private final ChatSearchSorter sorter = new ChatSearchSorter();
    private final ChatSearchHistory history = new ChatSearchHistory(20);
    private volatile ChatSearchStatistics lastStatistics = new ChatSearchStatistics(0, 0, 0, 0L);

    public ChatSearchService(ChatSearchRepository repository, ChatSearchSettings settings) {
        if (repository == null || settings == null) throw new IllegalArgumentException("repository and settings are required");
        ChatSearchSettingsValidation validation = new ChatSearchSettingsValidator().validate(settings);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
        this.repository = repository;
        this.settings = settings;
    }

    public boolean add(ChatSearchEntry entry) { return repository.add(entry); }
    public boolean remove(long id) { return repository.remove(id); }
    public void clear() { repository.clear(); }

    public ChatSearchResult search(String rawQuery) {
        long started = System.currentTimeMillis();
        if (!settings.isEnabled()) return new ChatSearchResult(ChatSearchStatus.DISABLED, new ArrayList<ChatSearchMatch>(), 0, "Chat search is disabled.");
        ChatSearchParseResult parsed = parser.parse(rawQuery, settings);
        if (!parsed.isSuccess()) return new ChatSearchResult(parsed.getStatus(), new ArrayList<ChatSearchMatch>(), 0, parsed.getMessage());
        history.record(rawQuery.trim());
        List<ChatSearchMatch> found = new ArrayList<ChatSearchMatch>();
        List<ChatSearchEntry> entries = repository.snapshot();
        for (ChatSearchEntry entry : entries) {
            ChatSearchMatch match = matcher.match(entry, parsed.getQuery());
            if (match != null) found.add(match);
        }
        List<ChatSearchMatch> sorted = sorter.sort(found, parsed.getQuery().getSortOrder());
        int total = sorted.size();
        List<ChatSearchMatch> limited = new ArrayList<ChatSearchMatch>(
            sorted.subList(0, Math.min(total, parsed.getQuery().getLimit())));
        ChatSearchStatus status = limited.isEmpty() ? ChatSearchStatus.NO_RESULTS : ChatSearchStatus.SUCCESS;
        lastStatistics = new ChatSearchStatistics(entries.size(), limited.size(), total,
            Math.max(0L, System.currentTimeMillis() - started));
        return new ChatSearchResult(status, limited, total, "");
    }

    public ChatSearchSnapshot snapshot() {
        return new ChatSearchSnapshot(settings, repository.size(), history.snapshot());
    }

    public ChatSearchStatistics getLastStatistics() { return lastStatistics; }
}