package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of the current rolling transcript and its effective settings. */
public final class EvidenceSnippetSnapshot {
    private final boolean enabled;
    private final int maximumLines;
    private final List<EvidenceLine> lines;

    public EvidenceSnippetSnapshot(boolean enabled, int maximumLines, List<EvidenceLine> lines) {
        this.enabled = enabled;
        this.maximumLines = maximumLines;
        this.lines = Collections.unmodifiableList(new ArrayList<EvidenceLine>(lines));
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumLines() { return maximumLines; }
    public int getSize() { return lines.size(); }
    public List<EvidenceLine> getLines() { return lines; }
}
