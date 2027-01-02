package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable selected transcript fragment and the metadata needed to display or export it. */
public final class EvidenceSnippet {
    private final List<EvidenceLine> lines;
    private final long createdAtMillis;
    private final String selectionDescription;

    public EvidenceSnippet(List<EvidenceLine> lines, long createdAtMillis,
            String selectionDescription) {
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("snippet lines cannot be empty");
        }
        if (createdAtMillis < 0L) {
            throw new IllegalArgumentException("createdAtMillis cannot be negative");
        }
        this.lines = Collections.unmodifiableList(new ArrayList<EvidenceLine>(lines));
        this.createdAtMillis = createdAtMillis;
        this.selectionDescription = selectionDescription == null ? "" : selectionDescription;
    }

    public List<EvidenceLine> getLines() { return lines; }
    public long getCreatedAtMillis() { return createdAtMillis; }
    public String getSelectionDescription() { return selectionDescription; }

    public String toPlainText() {
        StringBuilder text = new StringBuilder();
        for (EvidenceLine line : lines) {
            if (text.length() > 0) text.append('\n');
            text.append(line.getText());
        }
        return text.toString();
    }

    public int size() { return lines.size(); }
}
