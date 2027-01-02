package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.ArrayList;
import java.util.List;

/** Validates transcript capacity and line/snippet length bounds. */
public final class EvidenceSnippetSettingsValidator {
    public EvidenceSnippetSettingsValidation validate(EvidenceSnippetSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
            return new EvidenceSnippetSettingsValidation(errors);
        }
        if (settings.getMaximumLines() < 1) {
            errors.add("Maximum lines must be positive.");
        }
        if (settings.getMaximumLineLength() < 1) {
            errors.add("Maximum line length must be positive.");
        }
        if (settings.getMaximumSnippetLines() < 1
                || settings.getMaximumSnippetLines() > settings.getMaximumLines()) {
            errors.add("Maximum snippet lines must be positive and no greater than maximum lines.");
        }
        return new EvidenceSnippetSettingsValidation(errors);
    }
}
