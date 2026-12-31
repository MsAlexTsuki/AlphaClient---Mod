package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessRuleValidation {
    private final List<String>errors;
    public ContainerAccessRuleValidation(List<String>e) {
        errors=Collections.unmodifiableList(new ArrayList<String>(e));
    }
    public List<String>getErrors() {
        return errors;
    }
    public boolean isValid() {
        return errors.isEmpty();
    }
}
