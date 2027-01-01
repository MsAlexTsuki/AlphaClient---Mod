package com.alpharip.staffmod.chatdetectedeventtimers;

/** Stable outcomes for message processing. */
public enum ChatEventDetectionStatus {
    MATCHED,
    PARTIALLY_MATCHED,
    NO_MATCH,
    DISABLED,
    INVALID_MESSAGE,
    TIMER_LIMIT_REACHED
}
