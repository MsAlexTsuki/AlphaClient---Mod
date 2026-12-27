package com.alpharip.staffmod.prototypes.datedisplayhud;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Optional;

/** Event adapter only; registration must be performed by a separately approved integration. */
public final class DateDisplayHudEventHandler {
    private final DateDisplayHud hud;
    private final DateDisplayRenderAdapter renderer;
    public DateDisplayHudEventHandler(DateDisplayHud hud,DateDisplayRenderAdapter renderer){
        if(hud==null||renderer==null)throw new IllegalArgumentException("hud and renderer are required");
        this.hud=hud;this.renderer=renderer;
    }
    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Text event){
        if(event==null||event.type!=RenderGameOverlayEvent.ElementType.TEXT)return;
        Minecraft mc=Minecraft.getMinecraft();
        if(mc==null||mc.thePlayer==null||mc.theWorld==null||mc.fontRendererObj==null
                ||mc.gameSettings==null||mc.gameSettings.hideGUI||mc.gameSettings.showDebugInfo)return;
        Optional<DateDisplaySnapshot> snapshot=hud.createSnapshot();
        if(snapshot.isPresent())renderer.render(mc,snapshot.get());
    }
}
