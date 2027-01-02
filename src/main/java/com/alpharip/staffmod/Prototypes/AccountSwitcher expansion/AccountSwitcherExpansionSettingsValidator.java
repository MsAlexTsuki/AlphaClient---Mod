package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.List;

public final class AccountSwitcherExpansionSettingsValidator {
    public AccountSwitcherExpansionSettingsValidation validate(
            AccountSwitcherExpansionSettings settings) {
        List<String> errors = new ArrayList<String>();
        if (settings == null) {
            errors.add("Settings are required.");
            return new AccountSwitcherExpansionSettingsValidation(errors);
        }
        range(errors, "maximumAccounts", settings.getMaximumAccounts(), 1, 500);
        range(errors, "maximumHistory", settings.getMaximumHistory(), 1, 5000);
        range(errors, "maximumAliasLength", settings.getMaximumAliasLength(), 1, 120);
        range(errors, "maximumNoteLength", settings.getMaximumNoteLength(), 0, 2000);
        range(errors, "maximumTagsPerAccount", settings.getMaximumTagsPerAccount(), 0, 50);
        return new AccountSwitcherExpansionSettingsValidation(errors);
    }
    private void range(List<String> errors, String name, int value, int min, int max) {
        if (value < min || value > max) errors.add(name + " must be between " + min + " and " + max + ".");
    }
}
