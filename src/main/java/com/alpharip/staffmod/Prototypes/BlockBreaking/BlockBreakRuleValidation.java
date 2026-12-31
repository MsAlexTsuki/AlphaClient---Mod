package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakRuleValidation {
    public final List<String>errors;
    public BlockBreakRuleValidation(List<String>e) {
        errors=Collections.unmodifiableList(new ArrayList<String>(e));
    }
    public boolean isValid() {
        return errors.isEmpty();
    }
}
