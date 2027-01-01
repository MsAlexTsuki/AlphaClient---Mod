package com.alpharip.staffmod.chatclipboardhistory;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Coordinates explicit capture, privacy processing, retention, search and entry management. */
public final class ChatClipboardHistoryService {
    private final ClipboardHistoryRepository repository;
    private final ClipboardHistorySettings settings;
    private final ClipboardContentSanitizer sanitizer;
    private final ClipboardHistorySearchService searchService;
    private final ClipboardHistorySorter sorter;

    public ChatClipboardHistoryService() {
        this(new InMemoryClipboardHistoryRepository(),
            ClipboardHistorySettings.defaults(), new DefaultClipboardContentSanitizer());
    }

    public ChatClipboardHistoryService(ClipboardHistoryRepository repository,
            ClipboardHistorySettings settings, ClipboardContentSanitizer sanitizer) {
        if (repository == null || sanitizer == null) {
            throw new IllegalArgumentException("Repository and sanitizer must not be null.");
        }
        ClipboardHistorySettingsValidation validation =
            new ClipboardHistorySettingsValidator().validate(settings);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getErrors().toString());
        }
        this.repository = repository;
        this.settings = settings;
        this.sanitizer = sanitizer;
        this.searchService = new ClipboardHistorySearchService();
        this.sorter = new ClipboardHistorySorter();
    }

    public synchronized ClipboardCaptureResult capture(ClipboardCaptureRequest request) {
        if (!settings.isEnabled()) {
            return result(ClipboardCaptureStatus.DISABLED, "Clipboard history is disabled.", null);
        }
        if (request == null || request.getText() == null
                || request.getCapturedAtMillis() < 0L) {
            return result(ClipboardCaptureStatus.INVALID_INPUT,
                "Capture request, text or timestamp is invalid.", null);
        }
        String value = request.getText();
        if (settings.isTrimWhitespace()) value = value.trim();
        if (value.isEmpty()) {
            return result(ClipboardCaptureStatus.EMPTY_INPUT, "Empty text is not stored.", null);
        }
        if (value.length() > settings.getMaximumCharactersPerEntry()) {
            return result(ClipboardCaptureStatus.ENTRY_TOO_LARGE,
                "Text exceeds the configured entry-size limit.", null);
        }
        if (settings.isRedactSensitiveValues()) value = sanitizer.sanitize(value);
        if (value == null || value.trim().isEmpty()) {
            return result(ClipboardCaptureStatus.EMPTY_INPUT,
                "Text was empty after privacy processing.", null);
        }

        ClipboardHistoryEntry newest = repository.findNewest();
        if (settings.isDeduplicateConsecutive() && newest != null
                && newest.getText().equals(value)) {
            return result(ClipboardCaptureStatus.DUPLICATE,
                "The newest history entry already contains this text.", newest);
        }

        String source = settings.isRetainSourceLabels() ? request.getSourceLabel() : "";
        ClipboardHistoryEntry entry = new ClipboardHistoryEntry(
            UUID.randomUUID().toString(), value, source, request.getCapturedAtMillis());
        if (!repository.add(entry)) {
            return result(ClipboardCaptureStatus.STORAGE_REJECTED,
                "The repository rejected the entry.", null);
        }
        trimToCapacity();
        return result(ClipboardCaptureStatus.CAPTURED, "Clipboard text added to local history.", entry);
    }

    public synchronized List<ClipboardHistoryEntry> getEntries(ClipboardHistorySortOrder order) {
        return sorter.sort(repository.snapshot(), order);
    }

    public synchronized List<ClipboardHistoryMatch> search(ClipboardHistoryQuery query) {
        if (query == null) return java.util.Collections.emptyList();
        int limit = Math.min(query.getMaximumResults(), settings.getMaximumSearchResults());
        if (limit < 1) return java.util.Collections.emptyList();
        ClipboardHistoryQuery bounded = new ClipboardHistoryQuery(query.getText(),
            query.isCaseSensitive(), query.isSearchSourceLabels(), limit);
        return searchService.search(repository.snapshot(), bounded);
    }

    public synchronized ClipboardHistorySelection select(String id) {
        return new ClipboardHistorySelection(repository.findById(id));
    }

    public synchronized boolean remove(String id) { return repository.remove(id); }
    public synchronized void clear() { repository.clear(); }
    public synchronized int size() { return repository.size(); }

    public synchronized ClipboardHistorySnapshot snapshot() {
        return new ClipboardHistorySnapshot(settings.isEnabled(),
            getEntries(ClipboardHistorySortOrder.NEWEST_FIRST));
    }

    public ClipboardHistorySettings getSettings() { return settings; }

    private void trimToCapacity() {
        List<ClipboardHistoryEntry> entries = repository.snapshot();
        int excess = entries.size() - settings.getMaximumEntries();
        for (int i = 0; i < excess; i++) repository.remove(entries.get(i).getId());
    }

    private ClipboardCaptureResult result(ClipboardCaptureStatus status,
            String message, ClipboardHistoryEntry entry) {
        return new ClipboardCaptureResult(status, message, entry);
    }
}
