package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRuleValidation {
    private final List<String> errors;
    public AttackRuleValidation(List<String>e) {
        errors=Collections.unmodifiableList(new ArrayList<String>(e));
    }
    public boolean isValid() {
        return errors.isEmpty();
    }
    public List<String> getErrors() {
        return errors;
    }
}
