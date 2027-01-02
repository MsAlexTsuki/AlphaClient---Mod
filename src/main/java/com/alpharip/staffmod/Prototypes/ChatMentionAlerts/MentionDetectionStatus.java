package com.alpharip.staffmod.chatmentionalerts;

/** Outcome classification for one mention-detection request. */
public enum MentionDetectionStatus {
    PROCESSED,
    DISABLED,
    INVALID_INPUT,
    MESSAGE_TOO_LONG
}