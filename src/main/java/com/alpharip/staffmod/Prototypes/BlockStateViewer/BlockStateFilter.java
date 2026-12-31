package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Optional exact filters applied after the free-text query. */
public final class BlockStateFilter {
    private final String registryId,worldId,dimensionId;
    public BlockStateFilter(String registryId,String worldId,String dimensionId){this.registryId=clean(registryId);this.worldId=clean(worldId);this.dimensionId=clean(dimensionId);}
    private static String clean(String s){return s==null?"":s.trim();}
    public boolean matches(BlockStateSnapshot s){return (registryId.isEmpty()||s.getRegistryId().equalsIgnoreCase(registryId))&&(worldId.isEmpty()||s.getWorldId().equalsIgnoreCase(worldId))&&(dimensionId.isEmpty()||s.getDimensionId().equalsIgnoreCase(dimensionId));}
}
