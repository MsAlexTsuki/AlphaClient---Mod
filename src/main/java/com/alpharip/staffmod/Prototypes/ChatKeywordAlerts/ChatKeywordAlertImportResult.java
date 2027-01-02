package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable summary of a line-oriented rule import. */
public final class ChatKeywordAlertImportResult {
    private final int imported;
    private final List<String> errors;

    public ChatKeywordAlertImportResult(int imported, List<String> errors) {
        this.imported = imported;
        this.errors = Collections.unmodifiableList(new ArrayList<String>(
                errors == null ? Collections.<String>emptyList() : errors));
    }

    public int getImported() { return imported; }
    public List<String> getErrors() { return errors; }
}