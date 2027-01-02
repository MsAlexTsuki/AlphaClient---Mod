package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Immutable bounds and privacy settings for the rolling evidence transcript. */
public final class EvidenceSnippetSettings {
    private final boolean enabled;
    private final int maximumLines;
    private final int maximumLineLength;
    private final int maximumSnippetLines;
    private final boolean retainSourceLabels;

    public EvidenceSnippetSettings(boolean enabled, int maximumLines,
            int maximumLineLength, int maximumSnippetLines, boolean retainSourceLabels) {
        this.enabled = enabled;
        this.maximumLines = maximumLines;
        this.maximumLineLength = maximumLineLength;
        this.maximumSnippetLines = maximumSnippetLines;
        this.retainSourceLabels = retainSourceLabels;
    }

    public static EvidenceSnippetSettings defaults() {
        return new EvidenceSnippetSettings(true, 500, 12000, 250, false);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumLines() { return maximumLines; }
    public int getMaximumLineLength() { return maximumLineLength; }
    public int getMaximumSnippetLines() { return maximumSnippetLines; }
    public boolean isRetainSourceLabels() { return retainSourceLabels; }
}
