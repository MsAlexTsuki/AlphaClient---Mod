package com.alpharip.staffmod.blockguide;

import net.minecraftforge.client.event.RenderGameOverlayEvent;

/** Explicit integration entry point for an owner that already receives HUD overlay events. */
public final class BlockGuideOverlayHook {
    private final BlockGuideEventHandler handler;
    public BlockGuideOverlayHook(BlockGuideEventHandler handler) {
        if (handler == null) throw new IllegalArgumentException("handler");
        this.handler = handler;
    }
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        handler.onOverlay(event);
    }
}
