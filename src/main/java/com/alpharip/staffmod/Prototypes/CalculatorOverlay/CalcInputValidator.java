package com.alpharip.staffmod.Prototypes.CalculatorOverlay;

/** Bounds expression length and rejects unsupported characters before parsing. */
public final class CalcInputValidator {
    private CalcInputValidator() { }
    public static Validation validate(String input) {
        if (input == null || input.trim().isEmpty()) return new Validation(false, "Enter an expression.");
        if (input.length() > 256) return new Validation(false, "Expression is longer than 256 characters.");
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (!(Character.isDigit(c) || Character.isWhitespace(c) || c == '.' ||
                    c == '+' || c == '-' || c == '*' || c == '/' || c == '%' || c == '(' || c == ')'))
                return new Validation(false, "Unsupported character at position " + i + ".");
        }
        return new Validation(true, "");
    }
    public static final class Validation {
        private final boolean valid; private final String message;
        private Validation(boolean valid, String message) { this.valid = valid; this.message = message; }
        public boolean isValid() { return valid; }
        public String getMessage() { return message; }
    }
}