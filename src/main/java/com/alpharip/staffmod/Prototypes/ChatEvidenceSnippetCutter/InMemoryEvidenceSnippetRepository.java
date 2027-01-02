package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered process-local transcript storage. */
public final class InMemoryEvidenceSnippetRepository implements EvidenceSnippetRepository {
    private final Map<Long, EvidenceLine> lines = new LinkedHashMap<Long, EvidenceLine>();

    public synchronized boolean add(EvidenceLine line) {
        if (line == null || lines.containsKey(line.getSequence())) return false;
        lines.put(line.getSequence(), line);
        return true;
    }

    public synchronized EvidenceLine find(long sequence) {
        return lines.get(sequence);
    }

    public synchronized List<EvidenceLine> snapshot() {
        return Collections.unmodifiableList(new ArrayList<EvidenceLine>(lines.values()));
    }

    public synchronized boolean remove(long sequence) {
        return lines.remove(sequence) != null;
    }

    public synchronized void clear() { lines.clear(); }
    public synchronized int size() { return lines.size(); }
}
