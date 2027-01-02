package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable result for line-based mention rule imports. */
public final class MentionRuleImportResult {
    private final int imported;
    private final List<String> errors;
    public MentionRuleImportResult(int imported, List<String> errors) {
        this.imported = imported;
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }
    public int getImported() { return imported; }
    public List<String> getErrors() { return errors; }
}