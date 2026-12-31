package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.List;

/** Contract for extracting normalized properties from a runtime block state. */
public interface BlockStatePropertyReader {
    List<BlockStateProperty> readProperties(Object runtimeState);
}
