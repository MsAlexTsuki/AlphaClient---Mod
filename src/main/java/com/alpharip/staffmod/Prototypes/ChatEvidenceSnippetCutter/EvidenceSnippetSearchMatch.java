package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Immutable matching line and metadata indicating which field matched. */
public final class EvidenceSnippetSearchMatch {
    private final EvidenceLine line;
    private final boolean textMatched;
    private final boolean sourceLabelMatched;

    public EvidenceSnippetSearchMatch(EvidenceLine line, boolean textMatched,
            boolean sourceLabelMatched) {
        if (line == null) throw new IllegalArgumentException("line cannot be null");
        this.line = line;
        this.textMatched = textMatched;
        this.sourceLabelMatched = sourceLabelMatched;
    }

    public EvidenceLine getLine() { return line; }
    public boolean isTextMatched() { return textMatched; }
    public boolean isSourceLabelMatched() { return sourceLabelMatched; }
}
