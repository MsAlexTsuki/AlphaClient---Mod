// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloNametagCache;
import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import com.alpharip.staffmod.rankviewer.RankViewerRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Allows vanilla to render the local player's normal nametag in third person
 * while the Name Viewer module is enabled.
 */
@Mixin(RendererLivingEntity.class)
public abstract class LocalNameTagMixin {
    private static boolean alphaclient$sneakDecorationErrorLogged;

    @Shadow
    protected abstract boolean canRenderName(EntityLivingBase entity);
    @Inject(method = "canRenderName", at = @At("HEAD"), cancellable = true)
    private void alphaclient$allowLocalNameTag(EntityLivingBase entity,
                                                CallbackInfoReturnable<Boolean> callback) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (entity == null || entity.isInvisible() || minecraft == null || minecraft.thePlayer == null
                || minecraft.gameSettings == null || minecraft.gameSettings.thirdPersonView == 0
                || !entity.getUniqueID().equals(minecraft.thePlayer.getUniqueID())) {
            return;
        }

        AlphaModule module = AlphaModuleRegistry.find("name-viewer");
        if (module != null && module.isEnabled() && module.isUnlocked()) {
            callback.setReturnValue(true);
        }
    }
    /**
     * The sneaking-name path draws directly inside RendererLivingEntity rather
     * than Render.renderLivingLabel. Hide that vanilla text when Apollo has
     * supplied a replacement, while leaving renderName's TAIL badge hook intact.
     */
    @Redirect(
            method = "renderName",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/FontRenderer;drawString(Ljava/lang/String;III)I")
    )
    private int alphaclient$hideSneakingApolloVanillaName(FontRenderer fontRenderer,
                                                           String text, int x, int y, int color,
                                                           EntityLivingBase entity,
                                                           double renderX, double renderY,
                                                           double renderZ) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (entity != null && entity.isSneaking()
                && (minecraft == null || entity != minecraft.thePlayer)
                && !ApolloNametagCache.get(entity.getUniqueID()).isEmpty()) {
            return 0;
        }
        return fontRenderer.drawString(text, x, y, color);
    }

    @Redirect(
            method = "renderName",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/WorldRenderer;color(FFFF)Lnet/minecraft/client/renderer/WorldRenderer;")
    )
    private WorldRenderer alphaclient$hideSneakingApolloVanillaNameplateBackground(
            WorldRenderer worldRenderer, float red, float green, float blue, float alpha,
            EntityLivingBase entity, double renderX, double renderY, double renderZ) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (entity != null && entity.isSneaking()
                && (minecraft == null || entity != minecraft.thePlayer)
                && !ApolloNametagCache.get(entity.getUniqueID()).isEmpty()) {
            alpha = 0.0F;
        }
        return worldRenderer.color(red, green, blue, alpha);
    }

    @Redirect(
            method = "renderName",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/Tessellator;draw()V")
    )
    private void alphaclient$hideSneakingApolloVanillaNameplate(Tessellator tessellator,
                                                                EntityLivingBase entity,
                                                                double renderX, double renderY,
                                                                double renderZ) {
        Minecraft minecraft = Minecraft.getMinecraft();
        // Always finish the active WorldRenderer batch, including when Apollo
        // replaces the vanilla sneaking nametag.
        tessellator.draw();
    }

    /**
     * Vanilla renders sneaking nametags directly in RendererLivingEntity.renderName,
     * bypassing Render.renderLivingLabel (where the regular badge hook runs).
     */
    @Inject(method = "renderName", at = @At("TAIL"))
    private void alphaclient$renderSneakingRankBadge(EntityLivingBase entity,
                                                      double x, double y, double z,
                                                      CallbackInfo callbackInfo) {
        if (!(entity instanceof EntityPlayer) || !entity.isSneaking() || !this.canRenderName(entity)) {
            return;
        }

        RendererLivingEntity<?> renderer = (RendererLivingEntity<?>) (Object) this;
        RenderManager renderManager = renderer.getRenderManager();
        if (renderManager == null || renderManager.livingPlayer == null
                || entity.getDistanceSqToEntity(renderManager.livingPlayer) >= 1024.0D) {
            return;
        }

        try {
            RankViewerRenderer.renderVanillaNametagDecoration(
                    renderManager, entity, entity.getDisplayName().getFormattedText(), x, y, z);
        } catch (RuntimeException exception) {
            if (!alphaclient$sneakDecorationErrorLogged) {
                alphaclient$sneakDecorationErrorLogged = true;
                System.err.println("[AlphaClient] Sneaking nametag decoration failed:");
                exception.printStackTrace();
            }
        }
    }

}