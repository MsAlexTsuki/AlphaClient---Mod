package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterValidation {
    private final List<String>errors, warnings;
    public BlockCounterValidation(List<String>e, List<String>w) {
        errors=Collections.unmodifiableList(new ArrayList<String>(e));
        warnings=Collections.unmodifiableList(new ArrayList<String>(w));
    }
    public List<String>getErrors() {
        return errors;
    }
    public List<String>getWarnings() {
        return warnings;
    }
    public boolean isValid() {
        return errors.isEmpty();
    }
}
