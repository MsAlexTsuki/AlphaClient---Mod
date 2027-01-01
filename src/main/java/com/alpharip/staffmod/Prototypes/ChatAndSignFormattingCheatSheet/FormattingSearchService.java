package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Searches catalog entries by code, name, description, example, and category. */
public final class FormattingSearchService {
    private final FormattingCatalog catalog;

    public FormattingSearchService(FormattingCatalog catalog) {
        if (catalog == null) throw new IllegalArgumentException("catalog cannot be null");
        this.catalog = catalog;
    }

    public List<FormattingEntry> search(FormattingSearchQuery query) {
        if (query == null) query = new FormattingSearchQuery("", null);
        String term = query.getText().toLowerCase(Locale.ROOT);
        List<FormattingEntry> matches = new ArrayList<FormattingEntry>();
        for (FormattingEntry entry : catalog.getEntries()) {
            if (query.getCategory() != null && entry.getCategory() != query.getCategory()) continue;
            if (term.isEmpty() || contains(entry, term)) matches.add(entry);
        }
        return Collections.unmodifiableList(matches);
    }

    private boolean contains(FormattingEntry entry, String term) {
        return entry.getDisplayName().toLowerCase(Locale.ROOT).contains(term)
                || entry.getDescription().toLowerCase(Locale.ROOT).contains(term)
                || entry.getExample().toLowerCase(Locale.ROOT).contains(term)
                || String.valueOf(entry.getCode().getCode()).equals(term)
                || entry.getLegacySequence().toLowerCase(Locale.ROOT).equals(term)
                || entry.getCategory().name().toLowerCase(Locale.ROOT).contains(term);
    }
}
