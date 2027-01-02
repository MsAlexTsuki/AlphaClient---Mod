package com.alpharip.staffmod.chatevidencesnippetcutter;

/** Stable outcomes for transcript append, selection and validation operations. */
public enum EvidenceSnippetStatus {
    SUCCESS,
    DISABLED,
    INVALID_INPUT,
    INVALID_RANGE,
    EMPTY_RANGE,
    SNIPPET_TOO_LARGE,
    LINE_TOO_LARGE,
    CAPACITY_REACHED,
    NOT_FOUND
}
