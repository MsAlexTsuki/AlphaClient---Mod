package com.alpharip.staffmod.chathistory;

import java.util.ArrayList;
import java.util.List;

/** Coordinates caller-driven capture, retention, search, pinning and transcript snapshots. */
public final class ChatHistoryService {
    private final ChatHistoryRepository repository;
    private final ChatHistoryClock clock;
    private final ChatHistorySearchService searchService;
    private final ChatHistorySorter sorter;
    private final ChatHistorySettingsValidator settingsValidator;
    private ChatHistorySettings settings;
    private long nextId = 1L;

    public ChatHistoryService() {
        this(new InMemoryChatHistoryRepository(), ChatHistorySettings.defaults(),
            new SystemChatHistoryClock());
    }

    public ChatHistoryService(ChatHistoryRepository repository, ChatHistorySettings settings, ChatHistoryClock clock) {
        if (repository == null || clock == null) throw new IllegalArgumentException("Repository and clock are required.");
        this.repository = repository;
        this.clock = clock;
        this.searchService = new ChatHistorySearchService();
        this.sorter = new ChatHistorySorter();
        this.settingsValidator = new ChatHistorySettingsValidator();
        ChatHistorySettingsValidation validation = settingsValidator.validate(settings);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
        this.settings = settings;
        for (ChatHistoryEntry entry : repository.snapshot()) {
            if (entry.getId() >= nextId && entry.getId() < Long.MAX_VALUE) nextId = entry.getId() + 1L;
        }
    }

    public synchronized ChatHistoryResult capture(String text) {
        return capture(text, "", clock.currentTimeMillis());
    }

    public synchronized ChatHistoryResult capture(String text, String source, long timestamp) {
        if (!settings.isEnabled()) return result(ChatHistoryResultCode.DISABLED, "Chat history is disabled.", null);
        if (text == null || text.trim().isEmpty() || timestamp < 0L) {
            return result(ChatHistoryResultCode.INVALID_INPUT, "Text and timestamp are required.", null);
        }
        String normalized = text.trim();
        if (normalized.length() > settings.getMaximumTextLength()) {
            return result(ChatHistoryResultCode.TOO_LONG, "Chat line exceeds the configured text limit.", null);
        }
        List<ChatHistoryEntry> current = repository.snapshot();
        if (settings.isSuppressConsecutiveDuplicates() && !current.isEmpty()
                && current.get(current.size() - 1).getText().equals(normalized)) {
            return result(ChatHistoryResultCode.DUPLICATE, "Consecutive duplicate was not stored.", current.get(current.size() - 1));
        }
        if (nextId == Long.MAX_VALUE) return result(ChatHistoryResultCode.LIMIT_REACHED, "Entry ID space is exhausted.", null);
        String retainedSource = settings.isRetainSource() && source != null ? source.trim() : "";
        ChatHistoryEntry entry = new ChatHistoryEntry(nextId++, normalized, retainedSource, timestamp, false);
        if (!repository.add(entry)) return result(ChatHistoryResultCode.LIMIT_REACHED, "Repository rejected the entry.", null);
        trimToCapacity();
        return result(ChatHistoryResultCode.CAPTURED, "Chat line captured.", entry);
    }

    public synchronized ChatHistoryResult pin(long id, boolean pinned) {
        ChatHistoryEntry entry = repository.find(id);
        if (entry == null) return result(ChatHistoryResultCode.NOT_FOUND, "Entry was not found.", null);
        ChatHistoryEntry updated = entry.withPinned(pinned);
        repository.replace(updated);
        return result(ChatHistoryResultCode.UPDATED, "Pin state updated.", updated);
    }

    public synchronized ChatHistoryResult remove(long id) {
        return repository.remove(id)
            ? result(ChatHistoryResultCode.UPDATED, "Entry removed.", null)
            : result(ChatHistoryResultCode.NOT_FOUND, "Entry was not found.", null);
    }

    public synchronized ChatHistoryResult clear() {
        repository.clear();
        return result(ChatHistoryResultCode.CLEARED, "Chat history cleared.", null);
    }

    public synchronized void setEnabled(boolean enabled) { settings = settings.withEnabled(enabled); }
    public synchronized ChatHistorySettings getSettings() { return settings; }

    public synchronized List<ChatHistoryMatch> search(ChatHistoryQuery query) {
        return searchService.search(repository.snapshot(), query);
    }

    public synchronized List<ChatHistoryEntry> list(ChatHistorySortOrder order) {
        return sorter.sort(repository.snapshot(), order);
    }

    public synchronized ChatHistorySelection select(long id) {
        return ChatHistorySelection.found(repository.find(id));
    }

    public synchronized ChatHistorySnapshot snapshot() {
        return new ChatHistorySnapshot(settings.isEnabled(), settings.getMaximumEntries(), repository.snapshot());
    }

    public synchronized ChatHistoryStatistics statistics() {
        return new ChatHistoryStatistics(repository.snapshot());
    }

    private void trimToCapacity() {
        List<ChatHistoryEntry> entries = repository.snapshot();
        int excess = entries.size() - settings.getMaximumEntries();
        for (int i = 0; i < excess; i++) repository.remove(entries.get(i).getId());
    }

    private ChatHistoryResult result(ChatHistoryResultCode code, String message, ChatHistoryEntry entry) {
        return new ChatHistoryResult(code, message, entry);
    }
}