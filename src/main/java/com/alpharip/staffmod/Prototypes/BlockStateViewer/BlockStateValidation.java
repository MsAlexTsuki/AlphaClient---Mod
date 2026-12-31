package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable validation result. */
public final class BlockStateValidation {
    private final List<String> errors;
    public BlockStateValidation(List<String> errors){this.errors=Collections.unmodifiableList(new ArrayList<String>(errors));}
    public boolean isValid(){return errors.isEmpty();} public List<String> getErrors(){return errors;}
}
