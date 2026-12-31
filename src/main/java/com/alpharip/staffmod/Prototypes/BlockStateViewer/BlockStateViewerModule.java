package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Composition root for the standalone Block State Viewer prototype. */
public final class BlockStateViewerModule {
    private final BlockStateViewerService service;
    private final BlockStateSearchService search=new BlockStateSearchService();
    private final BlockStateFormatter formatter=new BlockStateFormatter();
    private final BlockStateDiffFormatter diffFormatter=new BlockStateDiffFormatter();
    private final BlockStateExporter exporter=new BlockStateExporter();
    public BlockStateViewerModule(){
        BlockStateSettings settings=BlockStateSettings.defaults();
        service=new BlockStateViewerService(settings,new InMemoryBlockStateHistoryStore(settings.getHistoryLimit()));
    }
    public BlockStateViewerService getService(){return service;}
    public BlockStateSearchService getSearch(){return search;}
    public BlockStateFormatter getFormatter(){return formatter;}
    public BlockStateDiffFormatter getDiffFormatter(){return diffFormatter;}
    public BlockStateExporter getExporter(){return exporter;}
}
