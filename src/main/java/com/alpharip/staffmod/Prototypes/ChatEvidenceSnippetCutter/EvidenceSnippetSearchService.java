package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Searches a transcript snapshot without changing stored lines or their order. */
public final class EvidenceSnippetSearchService {
    public List<EvidenceSnippetSearchMatch> search(List<EvidenceLine> lines,
            EvidenceSnippetSearchQuery query) {
        if (lines == null || query == null || query.getText().trim().isEmpty()
                || query.getMaximumResults() < 1) {
            return Collections.emptyList();
        }
        String needle = normalize(query.getText(), query.isCaseSensitive());
        List<EvidenceSnippetSearchMatch> matches = new ArrayList<EvidenceSnippetSearchMatch>();
        for (EvidenceLine line : lines) {
            boolean textMatch = normalize(line.getText(), query.isCaseSensitive()).contains(needle);
            boolean sourceMatch = query.isSearchSourceLabels()
                    && normalize(line.getSourceLabel(), query.isCaseSensitive()).contains(needle);
            if (textMatch || sourceMatch) {
                matches.add(new EvidenceSnippetSearchMatch(line, textMatch, sourceMatch));
                if (matches.size() >= query.getMaximumResults()) break;
            }
        }
        return Collections.unmodifiableList(matches);
    }

    private static String normalize(String value, boolean caseSensitive) {
        return caseSensitive ? value : value.toLowerCase(Locale.ROOT);
    }
}
