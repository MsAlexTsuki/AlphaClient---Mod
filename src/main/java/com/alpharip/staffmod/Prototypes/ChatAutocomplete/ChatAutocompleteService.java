package com.alpharip.staffmod.chatautocomplete;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Coordinates record storage, matching, ranking and immutable result creation. */
public final class ChatAutocompleteService {
    private final ChatAutocompleteRepository repository;
    private final ChatAutocompleteMatcher matcher;
    private final ChatAutocompleteRanker ranker;
    private final ChatAutocompleteValidator validator;
    private final ChatAutocompleteSettings settings;
    private long nextInsertionOrder;

    public ChatAutocompleteService() {
        this(new InMemoryChatAutocompleteRepository(),
            ChatAutocompleteSettings.defaults());
    }

    public ChatAutocompleteService(ChatAutocompleteRepository repository,
                                   ChatAutocompleteSettings settings) {
        if (repository == null || settings == null) {
            throw new IllegalArgumentException("Service dependencies must not be null.");
        }
        this.repository = repository;
        this.settings = settings;
        this.matcher = new ChatAutocompleteMatcher();
        this.ranker = new ChatAutocompleteRanker();
        this.validator = new ChatAutocompleteValidator();
        this.nextInsertionOrder = repository.snapshot().size();
    }

    public synchronized void addRecord(String value) {
        if (!validator.isValidRecord(value)) {
            return;
        }
        repository.add(new ChatAutocompleteRecord(
            UUID.randomUUID().toString(), value, System.currentTimeMillis(),
            nextInsertionOrder++
        ));
    }

    public synchronized List<ChatAutocompleteRecord> getRecords() {
        return repository.snapshot();
    }

    public synchronized void clearRecords() {
        repository.clear();
        nextInsertionOrder = 0L;
    }

    public ChatAutocompleteResult search(ChatAutocompleteQuery query,
                                         boolean enabled) {
        if (!enabled) {
            return result(ChatAutocompleteResultCode.DISABLED,
                "Chat autocomplete is disabled.", new ArrayList<ChatAutocompleteSuggestion>());
        }
        if (!validator.isValidQuery(query)) {
            return result(ChatAutocompleteResultCode.INVALID_QUERY,
                "Autocomplete query is invalid.", new ArrayList<ChatAutocompleteSuggestion>());
        }
        if (query.getPrefix().length() < settings.getMinimumQueryLength()) {
            return result(ChatAutocompleteResultCode.QUERY_TOO_SHORT,
                "The query is shorter than the configured minimum.",
                new ArrayList<ChatAutocompleteSuggestion>());
        }

        List<ChatAutocompleteMatch> matches = new ArrayList<ChatAutocompleteMatch>();
        for (ChatAutocompleteRecord record : repository.snapshot()) {
            ChatAutocompleteMatch match = matcher.match(record, query, settings);
            if (match != null) {
                matches.add(match);
            }
        }

        List<ChatAutocompleteMatch> ranked =
            ranker.rank(matches, settings.getMaximumSuggestions());
        List<ChatAutocompleteSuggestion> suggestions =
            new ArrayList<ChatAutocompleteSuggestion>();
        for (ChatAutocompleteMatch match : ranked) {
            suggestions.add(new ChatAutocompleteSuggestion(match));
        }
        if (suggestions.isEmpty()) {
            return result(ChatAutocompleteResultCode.NO_MATCHES,
                "No autocomplete suggestions matched.", suggestions);
        }
        return result(ChatAutocompleteResultCode.SUCCESS,
            "Autocomplete suggestions are available.", suggestions);
    }

    public ChatAutocompleteSnapshot snapshot(ChatAutocompleteResult result,
                                             boolean enabled,
                                             int selectedIndex) {
        if (result == null) {
            throw new IllegalArgumentException("Result must not be null.");
        }
        return new ChatAutocompleteSnapshot(enabled, repository.snapshot().size(),
            result.getSuggestions(), selectedIndex);
    }

    public ChatAutocompleteSettings getSettings() {
        return settings;
    }

    private ChatAutocompleteResult result(ChatAutocompleteResultCode code,
                                          String message,
                                          List<ChatAutocompleteSuggestion> suggestions) {
        return new ChatAutocompleteResult(code, message, suggestions);
    }
}
