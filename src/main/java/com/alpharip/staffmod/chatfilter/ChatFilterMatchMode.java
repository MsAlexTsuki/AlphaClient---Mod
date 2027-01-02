package com.alpharip.staffmod.chatfilter;

/** Supported matching strategies for a filter rule. */
public enum ChatFilterMatchMode {
    CONTAINS,
    EXACT,
    PREFIX,
    SUFFIX,
    REGEX
}
