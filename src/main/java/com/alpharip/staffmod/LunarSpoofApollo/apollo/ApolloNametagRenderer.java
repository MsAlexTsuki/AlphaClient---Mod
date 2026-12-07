// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

/**
 * Renders server-provided Apollo nametag lines without changing Alpha's
 * existing rank, clan-tag, or vanilla nametag rendering.
 */
public final class ApolloNametagRenderer {
    private static final int MAX_EXTRA_LINES = 3;
    private static final FloatBuffer COLOR_BUFFER = BufferUtils.createFloatBuffer(4);

    private ApolloNametagRenderer() {
    }

    public static void render(RenderManager renderManager, Entity entity, String vanillaName,
                              double x, double y, double z) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (renderManager == null || minecraft == null || minecraft.theWorld == null
                || minecraft.fontRendererObj == null || !(entity instanceof EntityPlayer)) {
            return;
        }

        EntityPlayer player = (EntityPlayer) entity;
        if (player.isInvisible()) {
            return;
        }

        List<String> sourceLines = ApolloNametagCache.get(player.getUniqueID());
        if (sourceLines.isEmpty()) {
            return;
        }

        List<String> displayLines = new ArrayList<String>();
        for (String jsonLine : sourceLines) {
            String text = extractText(jsonLine);
            if (text == null) {
                continue;
            }

            text = stripFormatting(text).trim();
            if (text.isEmpty()
                    || text.equalsIgnoreCase(player.getName())
                    || (vanillaName != null && text.equalsIgnoreCase(stripFormatting(vanillaName).trim()))) {
                continue;
            }

            displayLines.add(text);
            if (displayLines.size() >= MAX_EXTRA_LINES) {
                break;
            }
        }

        if (displayLines.isEmpty()) {
            return;
        }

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

        boolean sneaking = player.isSneaking();
        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(x, y + player.height + 0.5D, z);
            GlStateManager.rotate(-renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-0.026666668F, -0.026666668F, 0.026666668F);

            if (sneaking) {
                GlStateManager.translate(0.0F, 9.374999F, 0.0F);
            }

            GlStateManager.disableLighting();
            if (sneaking) {
                GlStateManager.enableDepth();
            } else {
                GlStateManager.disableDepth();
            }
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.depthMask(false);
            GlStateManager.enableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

            for (int index = 0; index < displayLines.size(); index++) {
                String line = displayLines.get(index);
                int width = minecraft.fontRendererObj.getStringWidth(line);
                int color = sneaking ? 0x20FFFFFF : 0xFFFFFFFF;
                minecraft.fontRendererObj.drawStringWithShadow(
                        line, -width / 2, -10 - (index * 10), color
                );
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

    private static String extractText(String json) {
        if (json == null || json.trim().isEmpty()) {
            return null;
        }

        try {
            JsonElement root = new JsonParser().parse(json);
            StringBuilder output = new StringBuilder();
            appendComponent(root, output);
            return output.toString();
        } catch (RuntimeException exception) {
            return json;
        }
    }

    private static void appendComponent(JsonElement element, StringBuilder output) {
        if (element == null || element.isJsonNull()) {
            return;
        }

        if (element.isJsonPrimitive()) {
            output.append(element.getAsString());
            return;
        }

        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            for (JsonElement child : array) {
                appendComponent(child, output);
            }
            return;
        }

        if (!element.isJsonObject()) {
            return;
        }

        JsonObject object = element.getAsJsonObject();
        if (object.has("text") && object.get("text").isJsonPrimitive()) {
            output.append(object.get("text").getAsString());
        } else if (object.has("translate") && object.get("translate").isJsonPrimitive()) {
            output.append(object.get("translate").getAsString());
        }

        if (object.has("with")) {
            appendComponent(object.get("with"), output);
        }
        if (object.has("extra")) {
            appendComponent(object.get("extra"), output);
        }
    }

    private static String stripFormatting(String value) {
        return value == null ? "" : value.replaceAll("(?i)\u00a7[0-9A-FK-OR]", "");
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
