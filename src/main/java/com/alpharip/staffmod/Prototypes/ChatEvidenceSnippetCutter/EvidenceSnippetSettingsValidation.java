package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable report describing all invalid evidence settings. */
public final class EvidenceSnippetSettingsValidation {
    private final List<String> errors;

    public EvidenceSnippetSettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
