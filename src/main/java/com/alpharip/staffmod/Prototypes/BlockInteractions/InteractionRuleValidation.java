package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleValidation {
    private final java.util.List<String> errors;
    public InteractionRuleValidation(java.util.List<String> e) {
        errors=java.util.Collections.unmodifiableList(new java.util.ArrayList<String>(e));
    }
    public boolean isValid() {
        return errors.isEmpty();
    }
    public java.util.List<String> getErrors() {
        return errors;
    }
}
