package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.List;

/** Converts data supplied by a future Minecraft integration into a domain snapshot. */
public final class BlockStateAdapter {
    private final BlockStatePropertyReader propertyReader;
    public BlockStateAdapter(BlockStatePropertyReader propertyReader){if(propertyReader==null)throw new IllegalArgumentException("propertyReader is required");this.propertyReader=propertyReader;}
    public BlockStateSnapshot adapt(BlockStateCapture capture,Object runtimeState){
        if(capture==null)throw new IllegalArgumentException("capture is required");
        List<BlockStateProperty> properties=propertyReader.readProperties(runtimeState);
        return new BlockStateSnapshot(capture.registryId,capture.displayName,capture.worldId,capture.dimensionId,
            capture.x,capture.y,capture.z,capture.metadata,capture.hardness,capture.light,capture.capturedAt,properties);
    }
}
