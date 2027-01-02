package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Immutable status, diagnostic message and optional selected snippet. */
public final class EvidenceSnippetResult {
    private final EvidenceSnippetStatus status;
    private final String message;
    private final EvidenceSnippet snippet;

    public EvidenceSnippetResult(EvidenceSnippetStatus status, String message,
            EvidenceSnippet snippet) {
        if (status == null) throw new IllegalArgumentException("status cannot be null");
        this.status = status;
        this.message = message == null ? "" : message;
        this.snippet = snippet;
    }

    public EvidenceSnippetStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public EvidenceSnippet getSnippet() { return snippet; }
    public boolean isSuccessful() { return status == EvidenceSnippetStatus.SUCCESS; }
}
