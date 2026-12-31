package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.ArrayList;
import java.util.List;

/** Validates incoming state snapshots against configured limits. */
public final class BlockStateValidator {
    public BlockStateValidation validate(BlockStateSnapshot snapshot,BlockStateSettings settings){
        List<String> errors=new ArrayList<String>();
        if(snapshot==null)errors.add("Snapshot is required");
        if(settings==null)errors.add("Settings are required");
        if(snapshot!=null&&settings!=null&&snapshot.getProperties().size()>settings.getMaxProperties())errors.add("Property count exceeds configured maximum");
        return new BlockStateValidation(errors);
    }
}
