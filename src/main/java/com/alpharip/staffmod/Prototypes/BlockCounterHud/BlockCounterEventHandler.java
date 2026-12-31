package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterEventHandler {
    private final BlockCounterService service;
    private final BlockCounterEventAdapter adapter;
    private final BlockCounterRefreshController refresh=new BlockCounterRefreshController();
    private final BlockCounterHudRenderer renderer=new BlockCounterHudRenderer();
    public BlockCounterEventHandler(BlockCounterService s, BlockCounterEventAdapter a) {
        service=s;
        adapter=a;
    }
    public void onClientTick(Object context, long tick) {
        if(service==null||adapter==null)return;
        if(refresh.shouldRefresh(tick, service.getSettings().getRefreshTicks())) {
            BlockCounterInventorySnapshot snapshot=adapter.captureInventory(context);
            service.refresh(snapshot);
        }
    }
    public void onOverlay(Object context) {
        if(service==null||adapter==null)return;
        BlockCounterVisibilityContext c=adapter.visibility(context);
        BlockCounterRenderModel model=renderer.renderModel(service, c, adapter.screenWidth(context), adapter.screenHeight(context), adapter.measureText("Blocks: 9999"), adapter.lineHeight());
        if(model.isVisible())adapter.draw(context, model);
    }
}
