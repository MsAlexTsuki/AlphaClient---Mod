package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable presentation snapshot for a future cheat-sheet screen. */
public final class CheatSheetSnapshot {
    private final boolean enabled;
    private final String searchQuery;
    private final List<FormattingEntry> entries;
    private final List<FormattingPreviewSegment> preview;

    public CheatSheetSnapshot(boolean enabled, String searchQuery,
                              List<FormattingEntry> entries,
                              List<FormattingPreviewSegment> preview) {
        this.enabled = enabled;
        this.searchQuery = searchQuery == null ? "" : searchQuery;
        this.entries = Collections.unmodifiableList(new ArrayList<FormattingEntry>(entries));
        this.preview = Collections.unmodifiableList(new ArrayList<FormattingPreviewSegment>(preview));
    }

    public boolean isEnabled() { return enabled; }
    public String getSearchQuery() { return searchQuery; }
    public List<FormattingEntry> getEntries() { return entries; }
    public List<FormattingPreviewSegment> getPreview() { return preview; }
}
