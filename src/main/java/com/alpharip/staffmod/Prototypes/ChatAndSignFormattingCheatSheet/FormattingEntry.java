package com.alpharip.staffmod.staffops.ideas;

/** Immutable searchable description of one legacy formatting code. */
public final class FormattingEntry {
    private final FormattingCode code;
    private final String description;
    private final String example;

    public FormattingEntry(FormattingCode code, String description, String example) {
        if (code == null) throw new IllegalArgumentException("code cannot be null");
        this.code = code;
        this.description = requireText(description, "description");
        this.example = requireText(example, "example");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be blank");
        }
        return value.trim();
    }

    public FormattingCode getCode() { return code; }
    public String getDescription() { return description; }
    public String getExample() { return example; }
    public String getLegacySequence() { return code.getLegacySequence(); }
    public String getDisplayName() { return code.getDisplayName(); }
    public FormattingCategory getCategory() { return code.getCategory(); }
}
