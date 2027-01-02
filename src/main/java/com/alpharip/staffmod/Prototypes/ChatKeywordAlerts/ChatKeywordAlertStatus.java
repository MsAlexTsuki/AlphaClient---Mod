package com.alpharip.staffmod.chatkeywordalerts;

/** Stable outcomes returned by keyword-alert processing and rule management. */
public enum ChatKeywordAlertStatus {
    MATCHED,
    NO_MATCH,
    DISABLED,
    COOLDOWN,
    INVALID_INPUT,
    LIMIT_REACHED,
    RULE_SAVED,
    RULE_REMOVED,
    NOT_FOUND
}