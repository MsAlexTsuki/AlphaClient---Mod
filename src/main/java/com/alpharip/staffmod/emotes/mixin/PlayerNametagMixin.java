package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.rankviewer.RankViewerRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Adds Alpha rank/clan decoration beside the vanilla 1.8.9 player nametag. */
@Mixin(Render.class)
public abstract class PlayerNametagMixin {
    private static boolean alphaclient$decorationErrorLogged;

    @Inject(method = "renderLivingLabel", at = @At("TAIL"))
    private void alphaclient$renderRankDecoration(Entity entity, String name,
                                                   double x, double y, double z, int maxDistance,
                                                   CallbackInfo callbackInfo) {
        try {
            RankViewerRenderer.renderVanillaNametagDecoration(
                    ((Render<?>) (Object) this).getRenderManager(), entity, name, x, y, z);
        } catch (RuntimeException exception) {
            // Decoration must never prevent Minecraft's vanilla nametag from rendering.
            if (!alphaclient$decorationErrorLogged) {
                alphaclient$decorationErrorLogged = true;
                System.err.println("[AlphaClient] Nametag decoration failed:");
                exception.printStackTrace();
            }
        }
    }
}
