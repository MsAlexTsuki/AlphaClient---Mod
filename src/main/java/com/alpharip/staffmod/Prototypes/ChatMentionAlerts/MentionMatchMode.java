package com.alpharip.staffmod.chatmentionalerts;

/** Controls how a configured mention token is matched in a chat message. */
public enum MentionMatchMode {
    EXACT_TOKEN,
    PREFIX_TOKEN,
    CONTAINS
}