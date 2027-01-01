package com.alpharip.staffmod.staffops.ideas;

/** Plain text and the style active when that text is rendered. */
public final class FormattingPreviewSegment {
    private final String text;
    private final FormattingStyle style;

    public FormattingPreviewSegment(String text, FormattingStyle style) {
        if (text == null || style == null) throw new IllegalArgumentException("text and style are required");
        this.text = text;
        this.style = style;
    }

    public String getText() { return text; }
    public FormattingStyle getStyle() { return style; }
}
