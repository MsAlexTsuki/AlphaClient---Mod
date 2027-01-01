package com.alpharip.staffmod.staffops.ideas;

/** Immutable search criteria for the formatting catalog. */
public final class FormattingSearchQuery {
    private final String text;
    private final FormattingCategory category;

    public FormattingSearchQuery(String text, FormattingCategory category) {
        this.text = text == null ? "" : text.trim();
        this.category = category;
    }

    public String getText() { return text; }
    public FormattingCategory getCategory() { return category; }
    public boolean isEmpty() { return text.isEmpty() && category == null; }
}
