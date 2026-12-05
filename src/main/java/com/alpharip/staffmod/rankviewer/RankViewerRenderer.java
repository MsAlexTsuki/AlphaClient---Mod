// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.rankviewer;

import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

/**
 * Supplies Alpha rank/clan decoration to the vanilla 1.8.9 nametag renderer.
 * Vanilla remains responsible for drawing the player name and its background.
 */
public final class RankViewerRenderer {
    private static final int BADGE_SIZE = 12;
    private static final int BADGE_GAP = 3;
    private static final float NAME_SCALE = 0.026666668F;

    private RankViewerRenderer() { }

    public static void renderVanillaNametagDecoration(RenderManager renderManager, Entity entity,
                                                       String vanillaName, double x, double y, double z) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null
                || minecraft.fontRendererObj == null || !(entity instanceof EntityPlayer)
                || entity.isInvisible()) return;

        EntityPlayer player = (EntityPlayer) entity;
        boolean localPlayer = player.getUniqueID().equals(minecraft.thePlayer.getUniqueID());
        AlphaRank rank = null;
        if (localPlayer) {
            AlphaModule nameViewer = AlphaModuleRegistry.find("name-viewer");
            if (minecraft.gameSettings != null && minecraft.gameSettings.thirdPersonView != 0
                    && nameViewer != null && nameViewer.isEnabled() && nameViewer.isUnlocked()) {
                rank = SupabaseCommunityService.getSignedInDisplayRank();
            }
        } else {
            rank = RankCache.INSTANCE.get(player.getUniqueID());
        }

        String clanTag = ClanTagCache.INSTANCE.get(player.getUniqueID());
        String clanColor = ClanTagCache.INSTANCE.getColor(player.getUniqueID());
        if (rank == null && (clanTag == null || clanTag.trim().isEmpty())) return;

        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(x, y + 0.5D, z);
            GlStateManager.rotate(-renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-NAME_SCALE, -NAME_SCALE, NAME_SCALE);
            GlStateManager.disableLighting();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.depthMask(false);

            if (rank != null) {
                int nameWidth = minecraft.fontRendererObj.getStringWidth(vanillaName);
                int badgeX = -nameWidth / 2 - BADGE_SIZE - BADGE_GAP;
                minecraft.getTextureManager().bindTexture(rank.texture());
                GlStateManager.color(1.0F, 1.0F, 1.0F, player.isSneaking() ? 0.125F : 1.0F);
                net.minecraft.client.gui.Gui.drawModalRectWithCustomSizedTexture(
                        badgeX, -1, 0.0F, 0.0F, BADGE_SIZE, BADGE_SIZE, BADGE_SIZE, BADGE_SIZE);
            }

            if (clanTag != null && !clanTag.trim().isEmpty()) {
                String label = "[" + clanTag + "]";
                int color = clanColor == null ? 0xFFFFD866 : clanColorToArgb(clanColor);
                if (player.isSneaking()) color = (color & 0x00FFFFFF) | 0x20000000;
                minecraft.fontRendererObj.drawStringWithShadow(
                        label, -minecraft.fontRendererObj.getStringWidth(label) / 2, -10, color);
            }
        } finally {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.depthMask(true);
            GlStateManager.enableLighting();
            GlStateManager.disableBlend();
            GlStateManager.popMatrix();
        }
    }

    private static int clanColorToArgb(String name) {
        String[] names = {"black","dark_blue","dark_green","dark_aqua","dark_red","dark_purple","gold","gray",
                "dark_gray","blue","green","aqua","red","light_purple","yellow","white"};
        int[] colors = {0x000000,0x0000AA,0x00AA00,0x00AAAA,0xAA0000,0xAA00AA,0xFFAA00,0xAAAAAA,
                0x555555,0x5555FF,0x55FF55,0x55FFFF,0xFF5555,0xFF55FF,0xFFFF55,0xFFFFFF};
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(name)) return 0xFF000000 | colors[i];
        }
        return 0xFFFFD866;
    }
}
