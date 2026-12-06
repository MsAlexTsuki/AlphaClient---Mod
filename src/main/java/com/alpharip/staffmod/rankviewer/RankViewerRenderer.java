// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.rankviewer;

import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

import java.nio.FloatBuffer;

/**
 * Adds Alpha rank badges and clan tags to vanilla player nametags.
 * The vanilla renderer remains responsible for drawing the player's name and label.
 */
public final class RankViewerRenderer {
    private static final int BADGE_SIZE = 12;
    private static final int BADGE_GAP = 3;
    private static final FloatBuffer COLOR_BUFFER = org.lwjgl.BufferUtils.createFloatBuffer(16);

    /**
     * Draws Alpha decorations at the exact position used by Minecraft's vanilla nametag.
     * The caller is injected at the tail of Render.renderLivingLabel, so the vanilla
     * name remains untouched and is rendered exactly once.
     */
    public static void renderVanillaNametagDecoration(
            net.minecraft.client.renderer.entity.RenderManager renderManager,
            net.minecraft.entity.Entity entity, String name,
            double x, double y, double z) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (renderManager == null || minecraft == null || minecraft.theWorld == null
                || minecraft.fontRendererObj == null || !(entity instanceof EntityPlayer)) return;

        EntityPlayer player = (EntityPlayer) entity;
        if (player.isInvisible()) return;

        boolean localPlayer = minecraft.thePlayer != null
                && minecraft.thePlayer.getUniqueID().equals(player.getUniqueID());
        AlphaRank rank;
        if (localPlayer) {
            AlphaModule module = AlphaModuleRegistry.find("name-viewer");
            boolean nameViewerEnabled = module != null && module.isEnabled() && module.isUnlocked();
            rank = nameViewerEnabled ? SupabaseCommunityService.getSignedInDisplayRank() : null;
            // If the signed-in account rank is temporarily unavailable, fall back to
            // the public Minecraft-UUID rank cache so the local badge is not omitted.
            if (nameViewerEnabled && rank == null) {
                rank = RankCache.INSTANCE.get(player.getUniqueID());
            }
        } else {
            rank = RankCache.INSTANCE.get(player.getUniqueID());
        }

        String clanTag = ClanTagCache.INSTANCE.get(player.getUniqueID());
        String clanTagColor = ClanTagCache.INSTANCE.getColor(player.getUniqueID());
        if (rank == null && (clanTag == null || clanTag.trim().isEmpty())) return;

        new RankViewerRenderer().drawNametagAddons(
                minecraft, player, rank, clanTag, name,
                x, y, z, renderManager.playerViewY, renderManager.playerViewX,
                0.026666668F, clanTagColor);
    }

    @SubscribeEvent
    public void onRenderPlayerSpecials(RenderLivingEvent.Specials.Pre event) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || event.entity == null || minecraft.theWorld == null
                || minecraft.fontRendererObj == null || !(event.entity instanceof EntityPlayer)) return;

        EntityPlayer player = (EntityPlayer) event.entity;
        if (player.isInvisible()) return;

        boolean localPlayer = minecraft.thePlayer != null
                && minecraft.thePlayer.getUniqueID().equals(player.getUniqueID());
        AlphaRank rank;
        if (localPlayer) {
            AlphaModule module = AlphaModuleRegistry.find("name-viewer");
            boolean nameViewerEnabled = module != null && module.isEnabled() && module.isUnlocked();
            rank = nameViewerEnabled ? SupabaseCommunityService.getSignedInDisplayRank() : null;
            // If the signed-in account rank is temporarily unavailable, fall back to
            // the public Minecraft-UUID rank cache so the local badge is not omitted.
            if (nameViewerEnabled && rank == null) {
                rank = RankCache.INSTANCE.get(player.getUniqueID());
            }
        } else {
            rank = RankCache.INSTANCE.get(player.getUniqueID());
        }

        String clanTag = ClanTagCache.INSTANCE.get(player.getUniqueID());
        String clanTagColor = ClanTagCache.INSTANCE.getColor(player.getUniqueID());
        if (rank == null && (clanTag == null || clanTag.trim().isEmpty())) return;

        // Do not cancel this event. Minecraft continues with its own vanilla nametag.
        // The badge is positioned beside the formatted vanilla display name.
        String vanillaName = player.getDisplayName().getFormattedText();
        drawNametagAddons(minecraft, player, rank, clanTag, vanillaName,
                event.x, event.y + player.height + 0.5D, event.z,
                minecraft.getRenderManager().playerViewY,
                minecraft.getRenderManager().playerViewX, 0.026666668F, clanTagColor);
    }

    @SubscribeEvent
    public void onRenderWorldLast(RenderWorldLastEvent event) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null
                || minecraft.gameSettings == null || minecraft.fontRendererObj == null) return;
        if (minecraft.gameSettings.thirdPersonView == 0) return;

        AlphaModule module = AlphaModuleRegistry.find("name-viewer");
        boolean nameViewerEnabled = module != null && module.isEnabled() && module.isUnlocked();
        // When Name Viewer is enabled, the vanilla nametag event handles the local player.
        if (nameViewerEnabled) return;

        // Preserve the independent local-player clan-tag display while Name Viewer is off.
        EntityPlayer player = minecraft.thePlayer;
        if (player.isInvisible()) return;
        String clanTag = ClanTagCache.INSTANCE.get(player.getUniqueID());
        if (clanTag == null || clanTag.trim().isEmpty()) return;

        double x = player.lastTickPosX + (player.posX - player.lastTickPosX) * event.partialTicks;
        double y = player.lastTickPosY + (player.posY - player.lastTickPosY) * event.partialTicks;
        double z = player.lastTickPosZ + (player.posZ - player.lastTickPosZ) * event.partialTicks;
        net.minecraft.client.renderer.entity.RenderManager renderManager = minecraft.getRenderManager();
        x -= renderManager.viewerPosX;
        y -= renderManager.viewerPosY;
        z -= renderManager.viewerPosZ;

        drawNametagAddons(minecraft, player, null, clanTag, "",
                x, y + player.height + 0.5D - (player.isSneaking() ? 0.25D : 0.0D), z,
                renderManager.playerViewY, renderManager.playerViewX, 0.026666668F,
                ClanTagCache.INSTANCE.getColor(player.getUniqueID()));
    }

    private void drawNametagAddons(Minecraft minecraft, EntityPlayer player, AlphaRank rank,
                                   String clanTag, String vanillaName,
                                   double x, double y, double z,
                                   float playerViewY, float playerViewX, float scale,
                                   String clanTagColorName) {
        boolean sneaking = player != null && player.isSneaking();
        float sneakAlpha = sneaking ? 0.125F : 1.0F;
        String clanLabel = clanTag == null || clanTag.trim().isEmpty() ? null : "[" + clanTag + "]";
        int clanLabelWidth = clanLabel == null ? 0 : minecraft.fontRendererObj.getStringWidth(clanLabel);
        int nameWidth = vanillaName == null ? 0 : minecraft.fontRendererObj.getStringWidth(vanillaName);

        boolean depthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        boolean lightingEnabled = GL11.glIsEnabled(GL11.GL_LIGHTING);
        boolean textureEnabled = GL11.glIsEnabled(GL11.GL_TEXTURE_2D);
        boolean blendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        int blendSrcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
        int blendDstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
        int blendSrcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
        int blendDstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);
        boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        COLOR_BUFFER.clear();
        GL11.glGetFloat(GL11.GL_CURRENT_COLOR, COLOR_BUFFER);
        float red = COLOR_BUFFER.get(0);
        float green = COLOR_BUFFER.get(1);
        float blue = COLOR_BUFFER.get(2);
        float alpha = COLOR_BUFFER.get(3);

        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(x, y, z);
            GlStateManager.rotate(-playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-scale, -scale, scale);
            GlStateManager.disableLighting();
            if (sneaking) GlStateManager.enableDepth();
            else GlStateManager.disableDepth();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.depthMask(false);
            GlStateManager.enableTexture2D();

            if (clanLabel != null) {
                int clanColor = getClanTagArgb(clanTagColorName);
                if (sneaking) clanColor = withAlpha(clanColor, sneakAlpha);
                minecraft.fontRendererObj.drawStringWithShadow(clanLabel, -clanLabelWidth / 2, -10, clanColor);
            }

            if (rank != null) {
                int badgeX = -nameWidth / 2 - BADGE_GAP - BADGE_SIZE;
                GlStateManager.pushMatrix();
                try {
                    minecraft.getTextureManager().bindTexture(rank.texture());
                    GlStateManager.color(1.0F, 1.0F, 1.0F, sneakAlpha);
                    Gui.drawModalRectWithCustomSizedTexture(
                            badgeX, -2, 0.0F, 0.0F,
                            BADGE_SIZE, BADGE_SIZE, BADGE_SIZE, BADGE_SIZE);
                } finally {
                    GlStateManager.popMatrix();
                }
            }
        } finally {
            GlStateManager.depthMask(depthMask);
            restoreCapability(GL11.GL_DEPTH_TEST, depthEnabled);
            restoreCapability(GL11.GL_LIGHTING, lightingEnabled);
            restoreCapability(GL11.GL_TEXTURE_2D, textureEnabled);
            GlStateManager.tryBlendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);
            restoreCapability(GL11.GL_BLEND, blendEnabled);
            GlStateManager.color(red, green, blue, alpha);
            GlStateManager.popMatrix();
        }
    }

    private static int withAlpha(int color, float alphaMultiplier) {
        int originalAlpha = (color >>> 24) & 0xFF;
        int alpha = Math.max(0, Math.min(255, Math.round(originalAlpha * alphaMultiplier)));
        return (color & 0x00FFFFFF) | (alpha << 24);
    }

    private static int getClanTagArgb(String colorName) {
        if (colorName == null) return 0xFFFFD866;
        String[] names = {"black","dark_blue","dark_green","dark_aqua","dark_red","dark_purple","gold","gray",
                "dark_gray","blue","green","aqua","red","light_purple","yellow","white"};
        int[] colors = {0x000000,0x0000AA,0x00AA00,0x00AAAA,0xAA0000,0xAA00AA,0xFFAA00,0xAAAAAA,
                0x555555,0x5555FF,0x55FF55,0x55FFFF,0xFF5555,0xFF55FF,0xFFFF55,0xFFFFFF};
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(colorName)) return 0xFF000000 | colors[i];
        }
        return 0xFFFFD866;
    }

    private static void restoreCapability(int capability, boolean enabled) {
        switch (capability) {
            case GL11.GL_DEPTH_TEST:
                if (enabled) GlStateManager.enableDepth();
                else GlStateManager.disableDepth();
                break;
            case GL11.GL_LIGHTING:
                if (enabled) GlStateManager.enableLighting();
                else GlStateManager.disableLighting();
                break;
            case GL11.GL_TEXTURE_2D:
                if (enabled) GlStateManager.enableTexture2D();
                else GlStateManager.disableTexture2D();
                break;
            case GL11.GL_BLEND:
                if (enabled) GlStateManager.enableBlend();
                else GlStateManager.disableBlend();
                break;
            default:
                throw new IllegalArgumentException("Unsupported OpenGL capability: " + capability);
        }
    }
}