package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.List;

/** UI-neutral operations for a future StaffMods evidence-snippet screen or export action. */
public final class EvidenceSnippetController {
    private final EvidenceSnippetService service;
    private final EvidenceSnippetExportFormatter formatter;

    public EvidenceSnippetController(EvidenceSnippetService service) {
        if (service == null) throw new IllegalArgumentException("service cannot be null");
        this.service = service;
        this.formatter = new EvidenceSnippetExportFormatter();
    }

    public EvidenceSnippetResult append(String text, String sourceLabel, long timestampMillis) {
        return service.append(text, sourceLabel, timestampMillis);
    }

    public EvidenceSnippetResult createSnippet(EvidenceSnippetRequest request) {
        return service.select(request);
    }

    public List<EvidenceSnippetSearchMatch> search(EvidenceSnippetSearchQuery query) {
        return service.search(query);
    }

    public String export(EvidenceSnippet snippet, boolean includeTimestamps,
            boolean includeSourceLabels) {
        return formatter.format(snippet, includeTimestamps, includeSourceLabels);
    }

    public EvidenceSnippetSnapshot snapshot() { return service.snapshot(); }
    public boolean removeLine(long sequence) { return service.remove(sequence); }
    public void clearTranscript() { service.clear(); }
}
