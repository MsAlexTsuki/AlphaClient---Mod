package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.rankviewer.RankViewerRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Adds Alpha rank/clan decoration beside the vanilla 1.8.9 player nametag. */
@Mixin(RenderManager.class)
public abstract class PlayerNametagMixin {
    @Inject(method = "renderLivingLabel", at = @At("HEAD"))
    private void alphaclient$renderRankDecoration(Entity entity, String name,
                                                   double x, double y, double z, int maxDistance,
                                                   CallbackInfo callbackInfo) {
        RankViewerRenderer.renderVanillaNametagDecoration(
                (RenderManager) (Object) this, entity, name, x, y, z);
    }
}
