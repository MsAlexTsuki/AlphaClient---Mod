package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AccountSwitcherExpansionSettingsValidation {
    private final List<String> errors;
    public AccountSwitcherExpansionSettingsValidation(List<String> errors) {
        this.errors = Collections.unmodifiableList(new ArrayList<String>(errors));
    }
    public boolean isValid() { return errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
}
