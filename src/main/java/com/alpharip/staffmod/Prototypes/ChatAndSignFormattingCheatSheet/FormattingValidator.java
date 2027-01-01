package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Validates preview/search text without rewriting user input. */
public final class FormattingValidator {
    private final int maximumInputLength;

    public FormattingValidator(int maximumInputLength) {
        if (maximumInputLength < 1) throw new IllegalArgumentException("maximumInputLength must be positive");
        this.maximumInputLength = maximumInputLength;
    }

    public FormattingValidation validate(String input) {
        List<String> errors = new ArrayList<String>();
        if (input == null) {
            errors.add("Input cannot be null.");
            return new FormattingValidation(errors);
        }
        if (input.length() > maximumInputLength) {
            errors.add("Input exceeds the configured maximum length of " + maximumInputLength + ".");
        }
        for (int index = 0; index < input.length(); index++) {
            char value = input.charAt(index);
            if (Character.isISOControl(value) && value != '\n' && value != '\r' && value != '\t') {
                errors.add("Input contains an unsupported control character.");
                break;
            }
        }
        return new FormattingValidation(errors);
    }
}
