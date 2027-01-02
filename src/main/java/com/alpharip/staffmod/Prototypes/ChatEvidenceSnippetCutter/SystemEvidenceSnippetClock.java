package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Default evidence clock backed by the system wall clock. */
public final class SystemEvidenceSnippetClock implements EvidenceSnippetClock {
    public long nowMillis() { return System.currentTimeMillis(); }
}
