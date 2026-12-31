package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.Locale;

/** Immutable search text and browser filters. */
public final class SIItemSearchQuery {
    private final String text;
    private final String category;
    private final boolean favouritesOnly;

    public SIItemSearchQuery(String text, String category, boolean favouritesOnly) {
        this.text = text == null ? "" : text.trim().toLowerCase(Locale.ENGLISH);
        this.category = category == null ? "*" : category;
        this.favouritesOnly = favouritesOnly;
    }

    public String getText() { return text; }
    public String getCategory() { return category; }
    public boolean isFavouritesOnly() { return favouritesOnly; }
}
