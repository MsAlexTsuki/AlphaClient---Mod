package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Converts parser tokens into UI-neutral preview segments. */
public final class FormattingPreview {
    private final FormattingParser parser;

    public FormattingPreview(FormattingParser parser) {
        if (parser == null) throw new IllegalArgumentException("parser cannot be null");
        this.parser = parser;
    }

    public List<FormattingPreviewSegment> build(String input, boolean allowAmpersandPrefix) {
        List<FormattingPreviewSegment> segments = new ArrayList<FormattingPreviewSegment>();
        FormattingStyle style = FormattingStyle.empty();
        for (FormattingToken token : parser.parse(input, allowAmpersandPrefix)) {
            if (token.getType() == FormattingToken.Type.CODE) {
                style = style.apply(token.getCode());
            } else if (!token.getText().isEmpty()) {
                segments.add(new FormattingPreviewSegment(token.getText(), style));
            }
        }
        return Collections.unmodifiableList(segments);
    }
}
