package com.alpharip.staffmod.chatfilter;

/** Stable outcomes returned by chat-filter evaluation and management. */
public enum ChatFilterResultCode {
    MATCHED,
    NO_MATCH,
    DISABLED,
    INVALID_INPUT,
    INPUT_TOO_LONG,
    RULE_LIMIT_REACHED,
    INVALID_RULE,
    INVALID_CONFIGURATION
}
