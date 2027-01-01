package com.alpharip.staffmod.chatautocomplete;

/** Stable result codes for search, selection and record management. */
public enum ChatAutocompleteResultCode {
    SUCCESS,
    DISABLED,
    QUERY_TOO_SHORT,
    NO_MATCHES,
    INVALID_QUERY,
    INVALID_RECORD,
    SUGGESTION_NOT_FOUND
}
