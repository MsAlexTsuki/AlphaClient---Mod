package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Coordinates caller-provided inventory capture and overlay rendering callbacks. */
public final class BlockCounterEventHandler {
    private final BlockCounterService service;
    private final BlockCounterEventAdapter adapter;
    private final BlockCounterRefreshController refresh =
            new BlockCounterRefreshController();
    private final BlockCounterHudRenderer renderer = new BlockCounterHudRenderer();

    public BlockCounterEventHandler(
            BlockCounterService service,
            BlockCounterEventAdapter adapter) {
        if (service == null) {
            throw new IllegalArgumentException("Block-counter service is required.");
        }
        this.service = service;
        this.adapter = adapter;
    }

    public void onClientTick(Object context, long tick) {
        if (adapter == null) {
            return;
        }
        if (refresh.shouldRefresh(tick, service.getSettings().getRefreshTicks())) {
            BlockCounterInventorySnapshot snapshot = adapter.captureInventory(context);
            service.refresh(snapshot);
        }
    }

    public void onOverlay(Object context) {
        if (adapter == null) {
            return;
        }

        BlockCounterVisibilityContext visibility = adapter.visibility(context);
        BlockCounterRenderModel model = renderer.renderModel(
                service,
                visibility,
                adapter.screenWidth(context),
                adapter.screenHeight(context),
                adapter.measureText("Blocks: 9999"),
                adapter.lineHeight());
        if (model != null && model.isVisible()) {
            adapter.draw(context, model);
        }
    }
}
