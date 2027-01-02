package com.alpharip.staffmod.chatkeywordalerts;

/** Supported matching strategies for a keyword rule. */
public enum ChatKeywordMatchMode {
    CONTAINS,
    EXACT,
    PREFIX,
    SUFFIX,
    REGEX
}