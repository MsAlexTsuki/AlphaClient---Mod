package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.List;

/** Coordinates catalog lookup, search, validation, and preview generation. */
public final class FormattingCheatSheetService {
    private final FormattingCatalog catalog;
    private final FormattingSearchService searchService;
    private final FormattingPreview preview;
    private FormattingValidator validator;
    private CheatSheetSettings settings;

    public FormattingCheatSheetService(CheatSheetSettings settings) {
        if (settings == null) throw new IllegalArgumentException("settings cannot be null");
        this.settings = settings;
        this.catalog = new FormattingCatalog();
        this.searchService = new FormattingSearchService(catalog);
        this.preview = new FormattingPreview(new FormattingParser());
        this.validator = new FormattingValidator(settings.getMaximumInputLength());
    }

    public synchronized void updateSettings(CheatSheetSettings settings) {
        if (settings == null) throw new IllegalArgumentException("settings cannot be null");
        this.settings = settings;
        this.validator = new FormattingValidator(settings.getMaximumInputLength());
    }

    public synchronized CheatSheetSettings getSettings() { return settings; }

    public synchronized List<FormattingEntry> search(String query, FormattingCategory category) {
        if (!settings.isEnabled()) return Collections.emptyList();
        FormattingValidation validation = validator.validate(query == null ? "" : query);
        if (!validation.isValid()) return Collections.emptyList();
        return searchService.search(new FormattingSearchQuery(query, category));
    }

    public synchronized FormattingValidation validate(String input) {
        return validator.validate(input);
    }

    public synchronized List<FormattingPreviewSegment> preview(String input) {
        if (!settings.isEnabled()) return Collections.emptyList();
        FormattingValidation validation = validator.validate(input);
        if (!validation.isValid()) return Collections.emptyList();
        return preview.build(input, settings.isAllowAmpersandPrefix());
    }

    public synchronized CheatSheetSnapshot snapshot(String query, FormattingCategory category,
                                                    String previewText) {
        List<FormattingEntry> entries = search(query, category);
        List<FormattingPreviewSegment> segments = preview(previewText);
        return new CheatSheetSnapshot(settings.isEnabled(), query, entries, segments);
    }

    public FormattingCatalog getCatalog() { return catalog; }
}
