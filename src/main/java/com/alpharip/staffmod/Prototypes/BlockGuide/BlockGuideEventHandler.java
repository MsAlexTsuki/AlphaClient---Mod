package com.alpharip.staffmod.blockguide;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Updates and renders the block guide from the standard HUD overlay event. */
public final class BlockGuideEventHandler {
    private final BlockGuide module;
    private final BlockGuideDataProvider provider;
    private final BlockGuideRenderer renderer;

    public BlockGuideEventHandler(BlockGuide module, BlockGuideDataProvider provider, BlockGuideRenderer renderer) {
        this.module = module;
        this.provider = provider;
        this.renderer = renderer;
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        if (event == null || event.type != RenderGameOverlayEvent.ElementType.ALL
                || !module.isRunning() || !module.isEnabled()) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.theWorld == null || mc.currentScreen != null) return;
        if (mc.objectMouseOver == null
                || mc.objectMouseOver.typeOfHit != net.minecraft.util.MovingObjectPosition.MovingObjectType.BLOCK) return;
        BlockGuideSnapshot snapshot = provider.inspectCurrentTarget();
        if (snapshot != null) renderer.render(snapshot, new ScaledResolution(mc));
    }
}
