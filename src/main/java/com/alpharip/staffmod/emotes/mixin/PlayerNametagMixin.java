package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloNametagRenderer;
import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloNametagCache;
import com.alpharip.staffmod.config.AlphaClientConfig;
import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import com.alpharip.staffmod.rankviewer.RankViewerRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Coordinates independent nametag decorations after vanilla has rendered its label.
 * Keeping both renderers behind one hook gives them a deterministic execution order
 * without merging their rendering logic.
 */
@Mixin(Render.class)
public abstract class PlayerNametagMixin {
    private static boolean alphaclient$decorationErrorLogged;
    private static boolean alphaclient$apolloErrorLogged;

    private static boolean alphaclient$hasApolloNametag(Entity entity) {
        if (entity == null || ApolloNametagCache.get(entity.getUniqueID()).isEmpty()) {
            return false;
        }

        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft != null && entity == minecraft.thePlayer) {
            if (!AlphaClientConfig.isApolloNametagsEnabled()
                    || minecraft.gameSettings == null || minecraft.gameSettings.thirdPersonView == 0) {
                return false;
            }

            AlphaModule nameViewer = AlphaModuleRegistry.find("name-viewer");
            return nameViewer != null && nameViewer.isEnabled() && nameViewer.isUnlocked();
        }

        AlphaModule factionNametags = AlphaModuleRegistry.find("faction-nametags");
        return factionNametags != null && factionNametags.isImplemented()
                && factionNametags.isEnabled();
    }

    /**
     * Replace the vanilla player label when Apollo has server-provided text.
     * The Apollo renderer draws that text at the vanilla nameplate position.
     */
    @Redirect(
            method = "renderLivingLabel",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/FontRenderer;drawString(Ljava/lang/String;III)I")
    )
    private int alphaclient$replaceVanillaNameWithApollo(FontRenderer fontRenderer, String text,
                                                          int x, int y, int color,
                                                          Entity entity, String name,
                                                          double renderX, double renderY,
                                                          double renderZ, int maxDistance) {
        if (alphaclient$hasApolloNametag(entity)) {
            return 0;
        }
        return fontRenderer.drawString(text, x, y, color);
    }

    /** Always finish the active vanilla nameplate batch to avoid leaving it open. */
    @Redirect(
            method = "renderLivingLabel",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/Tessellator;draw()V")
    )
    private void alphaclient$hideApolloVanillaNameplate(Tessellator tessellator,
                                                        Entity entity, String name,
                                                        double renderX, double renderY,
                                                        double renderZ, int maxDistance) {
        // Always finish the active WorldRenderer batch. Returning early here leaves
        // it in the building state and crashes the next entity renderer.
        tessellator.draw();
    }

    @Inject(method = "renderLivingLabel", at = @At("TAIL"))
    private void alphaclient$renderNametagDecorations(Entity entity, String name,
                                                       double x, double y, double z, int maxDistance,
                                                       CallbackInfo callbackInfo) {
        try {
            RankViewerRenderer.renderVanillaNametagDecoration(
                    ((Render<?>) (Object) this).getRenderManager(), entity, name, x, y, z);
        } catch (RuntimeException exception) {
            // Alpha decorations must never prevent vanilla or Apollo nametags from rendering.
            if (!alphaclient$decorationErrorLogged) {
                alphaclient$decorationErrorLogged = true;
                System.err.println("[AlphaClient] Nametag decoration failed:");
                exception.printStackTrace();
            }
        }

        // The inventory preview renders the local player entity through this same
        // vanilla label hook. Apollo server text belongs above world entities, not
        // above the player model rendered inside the GUI.
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft != null && entity == minecraft.thePlayer) {
            return;
        }

        // Sneaking labels are queued from RenderPlayerEvent.Post instead.
        // This avoids relying on vanilla's label hook and prevents duplicate Apollo lines.
        if (entity.isSneaking()) {
            return;
        }

        try {
            ApolloNametagRenderer.render(
                    ((Render<?>) (Object) this).getRenderManager(), entity, name, x, y, z);
        } catch (RuntimeException exception) {
            // Apollo decorations must never interfere with vanilla or Alpha nametags.
            if (!alphaclient$apolloErrorLogged) {
                alphaclient$apolloErrorLogged = true;
                System.err.println("[AlphaClient] Apollo nametag rendering failed:");
                exception.printStackTrace();
            }
        }
    }
}
