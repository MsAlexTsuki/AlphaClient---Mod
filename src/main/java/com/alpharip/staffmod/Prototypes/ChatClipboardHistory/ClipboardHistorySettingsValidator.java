package com.alpharip.staffmod.chatclipboardhistory;

import java.util.ArrayList;
import java.util.List;

/** Checks configured retention and result limits before service construction. */
public final class ClipboardHistorySettingsValidator {
    public ClipboardHistorySettingsValidation validate(ClipboardHistorySettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings must not be null.");
            return new ClipboardHistorySettingsValidation(errors);
        }
        if (settings.getMaximumEntries() < 1 || settings.getMaximumEntries() > 10000) {
            errors.add("Maximum entries must be between 1 and 10000.");
        }
        if (settings.getMaximumCharactersPerEntry() < 1
                || settings.getMaximumCharactersPerEntry() > 1000000) {
            errors.add("Maximum entry length must be between 1 and 1000000 characters.");
        }
        if (settings.getMaximumSearchResults() < 1
                || settings.getMaximumSearchResults() > 1000) {
            errors.add("Maximum search results must be between 1 and 1000.");
        }
        return new ClipboardHistorySettingsValidation(errors);
    }
}
