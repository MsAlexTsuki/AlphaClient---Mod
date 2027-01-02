package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.List;

/** Storage boundary for the bounded rolling transcript. */
public interface EvidenceSnippetRepository {
    boolean add(EvidenceLine line);
    EvidenceLine find(long sequence);
    List<EvidenceLine> snapshot();
    boolean remove(long sequence);
    void clear();
    int size();
}
