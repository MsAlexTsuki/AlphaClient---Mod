package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Injectable wall-clock boundary for timestamps and deterministic tests. */
public interface EvidenceSnippetClock {
    long nowMillis();
}
