package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable active legacy style state for preview segments. */
public final class FormattingStyle {
    private final FormattingCode color;
    private final List<FormattingCode> decorations;

    public FormattingStyle(FormattingCode color, List<FormattingCode> decorations) {
        this.color = color;
        this.decorations = Collections.unmodifiableList(
                new ArrayList<FormattingCode>(decorations == null
                        ? Collections.<FormattingCode>emptyList() : decorations));
    }

    public static FormattingStyle empty() {
        return new FormattingStyle(null, Collections.<FormattingCode>emptyList());
    }

    public FormattingCode getColor() { return color; }
    public List<FormattingCode> getDecorations() { return decorations; }
    public boolean isBold() { return decorations.contains(FormattingCode.BOLD); }
    public boolean isItalic() { return decorations.contains(FormattingCode.ITALIC); }
    public boolean isUnderlined() { return decorations.contains(FormattingCode.UNDERLINE); }
    public boolean isStrikethrough() { return decorations.contains(FormattingCode.STRIKETHROUGH); }
    public boolean isObfuscated() { return decorations.contains(FormattingCode.OBFUSCATED); }

    public FormattingStyle apply(FormattingCode code) {
        if (code == FormattingCode.RESET) return empty();
        if (code.getCategory() == FormattingCategory.COLOR) {
            return new FormattingStyle(code, Collections.<FormattingCode>emptyList());
        }
        List<FormattingCode> updated = new ArrayList<FormattingCode>(decorations);
        if (!updated.contains(code)) updated.add(code);
        return new FormattingStyle(color, updated);
    }
}
