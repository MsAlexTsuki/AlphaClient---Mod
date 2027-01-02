package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Coordinates bounded line capture, selection, search, snapshots and transcript cleanup. */
public final class EvidenceSnippetService {
    private final EvidenceSnippetRepository repository;
    private final EvidenceSnippetSettings settings;
    private final EvidenceSnippetClock clock;
    private final EvidenceSnippetSearchService searchService;
    private long nextSequence = 1L;

    public EvidenceSnippetService() {
        this(new InMemoryEvidenceSnippetRepository(), EvidenceSnippetSettings.defaults(),
                new SystemEvidenceSnippetClock());
    }

    public EvidenceSnippetService(EvidenceSnippetRepository repository,
            EvidenceSnippetSettings settings, EvidenceSnippetClock clock) {
        if (repository == null || clock == null) {
            throw new IllegalArgumentException("Repository and clock are required.");
        }
        EvidenceSnippetSettingsValidation validation =
                new EvidenceSnippetSettingsValidator().validate(settings);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getErrors().toString());
        }
        this.repository = repository;
        this.settings = settings;
        this.clock = clock;
        this.searchService = new EvidenceSnippetSearchService();
        List<EvidenceLine> existing = repository.snapshot();
        if (!existing.isEmpty()) {
            long last = existing.get(existing.size() - 1).getSequence();
            if (last == Long.MAX_VALUE) {
                throw new IllegalArgumentException("Repository sequence is exhausted.");
            }
            nextSequence = last + 1L;
            trimToCapacity();
        }
    }

    public synchronized EvidenceSnippetResult append(String text) {
        return append(text, "", clock.nowMillis());
    }

    public synchronized EvidenceSnippetResult append(String text, String sourceLabel,
            long timestampMillis) {
        if (!settings.isEnabled()) {
            return result(EvidenceSnippetStatus.DISABLED, "Evidence capture is disabled.", null);
        }
        if (text == null || timestampMillis < 0L) {
            return result(EvidenceSnippetStatus.INVALID_INPUT,
                    "Text and a non-negative timestamp are required.", null);
        }
        if (text.length() > settings.getMaximumLineLength()) {
            return result(EvidenceSnippetStatus.LINE_TOO_LARGE,
                    "Line exceeds the configured character limit.", null);
        }
        if (nextSequence == Long.MAX_VALUE) {
            return result(EvidenceSnippetStatus.CAPACITY_REACHED,
                    "Transcript sequence capacity is exhausted.", null);
        }
        String retainedSource = settings.isRetainSourceLabels() ? sourceLabel : "";
        EvidenceLine line = new EvidenceLine(nextSequence, text, retainedSource, timestampMillis);
        if (!repository.add(line)) {
            return result(EvidenceSnippetStatus.CAPACITY_REACHED,
                    "Repository rejected the new transcript line.", null);
        }
        nextSequence++;
        trimToCapacity();
        return result(EvidenceSnippetStatus.SUCCESS, "Transcript line captured.", null);
    }

    public synchronized EvidenceSnippetResult select(EvidenceSnippetRequest request) {
        if (!settings.isEnabled()) {
            return result(EvidenceSnippetStatus.DISABLED, "Evidence capture is disabled.", null);
        }
        if (request == null) {
            return result(EvidenceSnippetStatus.INVALID_INPUT, "Selection request is required.", null);
        }
        List<EvidenceLine> lines = repository.snapshot();
        if (lines.isEmpty()) {
            return result(EvidenceSnippetStatus.EMPTY_RANGE, "Transcript is empty.", null);
        }

        int first;
        int lastExclusive;
        String description;
        if (request.getMode() == EvidenceSnippetRequest.Mode.INDEX_RANGE) {
            first = request.getStartIndex();
            lastExclusive = request.getEndIndexExclusive();
            if (first < 0 || lastExclusive > lines.size() || first >= lastExclusive) {
                return result(EvidenceSnippetStatus.INVALID_RANGE,
                        "Index range is outside the current transcript.", null);
            }
            description = "indices " + first + " to " + lastExclusive + " (end exclusive)";
        } else {
            if (request.getStartTimeMillis() < 0L
                    || request.getEndTimeMillis() < request.getStartTimeMillis()) {
                return result(EvidenceSnippetStatus.INVALID_RANGE,
                        "Time range is invalid.", null);
            }
            first = -1;
            lastExclusive = -1;
            for (int i = 0; i < lines.size(); i++) {
                long time = lines.get(i).getTimestampMillis();
                if (time >= request.getStartTimeMillis()
                        && time <= request.getEndTimeMillis()) {
                    if (first < 0) first = i;
                    lastExclusive = i + 1;
                }
            }
            if (first < 0) {
                return result(EvidenceSnippetStatus.EMPTY_RANGE,
                        "No transcript lines fall inside the requested time range.", null);
            }
            description = "timestamps " + request.getStartTimeMillis()
                    + " to " + request.getEndTimeMillis();
        }

        first = Math.max(0, first - request.getContextBefore());
        lastExclusive = (int) Math.min((long) lines.size(),
                (long) lastExclusive + request.getContextAfter());
        if (lastExclusive - first > settings.getMaximumSnippetLines()) {
            return result(EvidenceSnippetStatus.SNIPPET_TOO_LARGE,
                    "Selected range and context exceed the snippet limit.", null);
        }
        List<EvidenceLine> selected = new ArrayList<EvidenceLine>(
                lines.subList(first, lastExclusive));
        EvidenceSnippet snippet = new EvidenceSnippet(selected, clock.nowMillis(), description);
        return result(EvidenceSnippetStatus.SUCCESS, "Evidence snippet created.", snippet);
    }

    public synchronized List<EvidenceSnippetSearchMatch> search(EvidenceSnippetSearchQuery query) {
        if (!settings.isEnabled() || query == null) return Collections.emptyList();
        int limit = Math.min(query.getMaximumResults(), settings.getMaximumLines());
        if (limit < 1) return Collections.emptyList();
        EvidenceSnippetSearchQuery bounded = new EvidenceSnippetSearchQuery(
                query.getText(), query.isCaseSensitive(), query.isSearchSourceLabels(), limit);
        return searchService.search(repository.snapshot(), bounded);
    }

    public synchronized boolean remove(long sequence) {
        return repository.remove(sequence);
    }

    public synchronized void clear() {
        repository.clear();
    }

    public synchronized EvidenceSnippetSnapshot snapshot() {
        return new EvidenceSnippetSnapshot(settings.isEnabled(),
                settings.getMaximumLines(), repository.snapshot());
    }

    public EvidenceSnippetSettings getSettings() { return settings; }

    private void trimToCapacity() {
        List<EvidenceLine> lines = repository.snapshot();
        int excess = lines.size() - settings.getMaximumLines();
        for (int i = 0; i < excess; i++) {
            repository.remove(lines.get(i).getSequence());
        }
    }

    private static EvidenceSnippetResult result(EvidenceSnippetStatus status,
            String message, EvidenceSnippet snippet) {
        return new EvidenceSnippetResult(status, message, snippet);
    }
}
