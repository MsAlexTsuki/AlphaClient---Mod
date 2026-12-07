// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lunarclient.apollo.hologram.v1.DisplayHologramMessage;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

/** Renders Apollo Hologram module messages at their server-defined world locations. */
public final class ApolloHologramRenderer {
    private static final float TEXT_SCALE = 0.025F;
    private static final int LINE_HEIGHT = 10;
    private static final double STACK_GAP = 0.05D;
    private static final FloatBuffer COLOR_BUFFER = BufferUtils.createFloatBuffer(16);

    @SubscribeEvent
    public void onRenderWorldLast(RenderWorldLastEvent event) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.theWorld == null || minecraft.thePlayer == null
                || minecraft.fontRendererObj == null) {
            return;
        }

        List<DisplayHologramMessage> holograms = ApolloHologramCache.snapshot();
        if (holograms.isEmpty()) {
            return;
        }

        RenderManager renderManager = minecraft.getRenderManager();
        if (renderManager == null) {
            return;
        }

        List<DisplayHologramMessage> orderedHolograms =
                new ArrayList<DisplayHologramMessage>(holograms);
        Collections.sort(orderedHolograms, new Comparator<DisplayHologramMessage>() {
            @Override
            public int compare(DisplayHologramMessage first, DisplayHologramMessage second) {
                return first.getId().compareTo(second.getId());
            }
        });

        float yawRadians = (float) Math.toRadians(renderManager.playerViewY);
        float pitchRadians = (float) Math.toRadians(renderManager.playerViewX);
        double cosYaw = Math.cos(yawRadians);
        double sinYaw = Math.sin(yawRadians);
        double cosPitch = Math.cos(pitchRadians);
        double sinPitch = Math.sin(pitchRadians);

        // Match the exact OpenGL transform order in renderHologram:
        // rotate(-yaw, Y) followed by rotate(pitch, X).
        // Transforming local billboard X and Y through that matrix gives:
        double rightX = cosYaw;
        double rightY = 0.0D;
        double rightZ = sinYaw;
        double upX = -sinYaw * sinPitch;
        double upY = cosPitch;
        double upZ = cosYaw * sinPitch;

        List<PlacedText> placedTexts = new ArrayList<PlacedText>();
        for (DisplayHologramMessage hologram : orderedHolograms) {
            try {
                if (hologram == null || !hologram.hasLocation()
                        || hologram.getAdventureJsonLinesCount() == 0) {
                    continue;
                }

                double worldX = hologram.getLocation().getX();
                double worldY = resolveAnchorY(minecraft, worldX,
                        hologram.getLocation().getY(), hologram.getLocation().getZ());
                double worldZ = hologram.getLocation().getZ();

                TextMetrics metrics = measureText(minecraft, hologram);
                if (metrics.lineCount == 0) {
                    continue;
                }

                double relativeX = worldX - renderManager.viewerPosX;
                double relativeY = worldY - renderManager.viewerPosY;
                double relativeZ = worldZ - renderManager.viewerPosZ;
                double screenX = relativeX * rightX + relativeY * rightY + relativeZ * rightZ;
                double screenY = relativeX * upX + relativeY * upY + relativeZ * upZ;

                double halfWidth = metrics.width * TEXT_SCALE * 0.5D + 0.025D;
                double textBottom = screenY + 0.05D;
                double textTop = screenY + metrics.lineCount * LINE_HEIGHT * TEXT_SCALE;
                double verticalOffset = resolveVisualOverlap(placedTexts,
                        screenX - halfWidth, screenX + halfWidth, textBottom, textTop);

                placedTexts.add(new PlacedText(
                        screenX - halfWidth, screenX + halfWidth,
                        textBottom + verticalOffset, textTop + verticalOffset
                ));

                renderHologram(minecraft, renderManager, hologram,
                        worldX + upX * verticalOffset,
                        worldY + upY * verticalOffset,
                        worldZ + upZ * verticalOffset);
            } catch (RuntimeException exception) {
                System.err.println("[AlphaClient] Apollo hologram rendering failed for ID '"
                        + (hologram == null ? "null" : hologram.getId()) + "':");
                exception.printStackTrace();
            }
        }
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        ApolloHologramCache.clear();
    }

    private static void renderHologram(Minecraft minecraft, RenderManager renderManager,
                                       DisplayHologramMessage hologram,
                                       double worldX, double worldY, double worldZ) {
        if (hologram == null || !hologram.hasLocation() || hologram.getAdventureJsonLinesCount() == 0) {
            return;
        }

        List<String> lines = new ArrayList<String>();
        for (String jsonLine : hologram.getAdventureJsonLinesList()) {
            String formatted = toLegacyText(jsonLine);
            if (formatted != null && !formatted.trim().isEmpty()) {
                lines.add(formatted);
            }
        }
        if (lines.isEmpty()) {
            return;
        }

        double x = worldX - renderManager.viewerPosX;
        double y = worldY - renderManager.viewerPosY;
        double z = worldZ - renderManager.viewerPosZ;

        boolean depthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        boolean lightingEnabled = GL11.glIsEnabled(GL11.GL_LIGHTING);
        boolean textureEnabled = GL11.glIsEnabled(GL11.GL_TEXTURE_2D);
        boolean blendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        int blendSrcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
        int blendDstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
        int blendSrcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
        int blendDstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);
        boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        int depthFunction = GL11.glGetInteger(GL11.GL_DEPTH_FUNC);

        COLOR_BUFFER.clear();
        GL11.glGetFloat(GL11.GL_CURRENT_COLOR, COLOR_BUFFER);
        float red = COLOR_BUFFER.get(0);
        float green = COLOR_BUFFER.get(1);
        float blue = COLOR_BUFFER.get(2);
        float alpha = COLOR_BUFFER.get(3);

        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(x, y, z);
            GlStateManager.rotate(-renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-TEXT_SCALE, -TEXT_SCALE, TEXT_SCALE);

            GlStateManager.disableLighting();
            // Apollo holograms must respect the world depth buffer in AlphaClient.
            // Keep depth testing enabled so blocks and rendered entities occlude the text.
            GlStateManager.enableDepth();
            GlStateManager.depthFunc(GL11.GL_LEQUAL);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.depthMask(false);
            GlStateManager.enableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

            for (int index = 0; index < lines.size(); index++) {
                String line = lines.get(index);
                int width = minecraft.fontRendererObj.getStringWidth(line);
                // Apollo line order is top-to-bottom. With the negative billboard Y scale,
                // negative local offsets move text upward; reserve one line height above the anchor.
                int yOffset = -(lines.size() - index) * LINE_HEIGHT;
                if (hologram.getShowBackground()) {
                    drawBackground(width, yOffset);
                }

                if (hologram.getShowShadow()) {
                    minecraft.fontRendererObj.drawStringWithShadow(line, -width / 2, yOffset, 0xFFFFFFFF);
                } else {
                    minecraft.fontRendererObj.drawString(line, -width / 2, yOffset, 0xFFFFFFFF);
                }
            }
        } finally {
            GlStateManager.depthMask(depthMask);
            GlStateManager.depthFunc(depthFunction);
            restoreCapability(GL11.GL_DEPTH_TEST, depthEnabled);
            restoreCapability(GL11.GL_LIGHTING, lightingEnabled);
            restoreCapability(GL11.GL_TEXTURE_2D, textureEnabled);
            GlStateManager.tryBlendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);
            restoreCapability(GL11.GL_BLEND, blendEnabled);
            GlStateManager.color(red, green, blue, alpha);
            GlStateManager.popMatrix();
        }
    }

    private static TextMetrics measureText(Minecraft minecraft,
                                            DisplayHologramMessage hologram) {
        int lineCount = 0;
        int maxWidth = 0;
        for (String jsonLine : hologram.getAdventureJsonLinesList()) {
            String formatted = toLegacyText(jsonLine);
            if (formatted != null && !formatted.trim().isEmpty()) {
                lineCount++;
                maxWidth = Math.max(maxWidth, minecraft.fontRendererObj.getStringWidth(formatted));
            }
        }
        return new TextMetrics(lineCount, maxWidth);
    }

    /**
     * Resolves collisions between the actual camera-facing text rectangles.
     * A hologram is moved only when its rendered text would overlap text already
     * placed during this frame. The offset is measured in billboard-plane units.
     */
    private static double resolveVisualOverlap(List<PlacedText> placedTexts,
                                               double left, double right,
                                               double bottom, double top) {
        double totalOffset = 0.0D;
        for (int pass = 0; pass <= placedTexts.size(); pass++) {
            double requiredOffset = 0.0D;
            for (PlacedText placed : placedTexts) {
                boolean horizontalOverlap = right > placed.left && left < placed.right;
                boolean verticalOverlap = top + totalOffset > placed.bottom
                        && bottom + totalOffset < placed.top;
                if (horizontalOverlap && verticalOverlap) {
                    requiredOffset = Math.max(requiredOffset,
                            placed.top + STACK_GAP - (bottom + totalOffset));
                }
            }

            if (requiredOffset <= 1.0E-4D) {
                break;
            }
            totalOffset += requiredOffset;
        }
        return totalOffset;
    }

    private static final class TextMetrics {
        private final int lineCount;
        private final int width;

        private TextMetrics(int lineCount, int width) {
            this.lineCount = lineCount;
            this.width = width;
        }
    }

    private static final class PlacedText {
        private final double left;
        private final double right;
        private final double bottom;
        private final double top;

        private PlacedText(double left, double right, double bottom, double top) {
            this.left = left;
            this.right = right;
            this.bottom = bottom;
            this.top = top;
        }
    }

    /**
     * Keeps a server-provided hologram anchor from being buried inside the block or
     * entity it is attached to. The server coordinates remain untouched; only the
     * render anchor is raised when that exact point is inside a collision box.
     */
    private static double resolveAnchorY(Minecraft minecraft, double x, double y, double z) {
        if (minecraft == null || minecraft.theWorld == null) {
            return y;
        }

        final double epsilon = 1.0E-4D;
        double resolvedY = y;
        BlockPos basePos = new BlockPos(
                MathHelper.floor_double(x),
                MathHelper.floor_double(y),
                MathHelper.floor_double(z)
        );

        // Check nearby block collision boxes, including partial-height blocks such as chests.
        for (int offsetX = -1; offsetX <= 1; offsetX++) {
            for (int offsetY = -1; offsetY <= 1; offsetY++) {
                for (int offsetZ = -1; offsetZ <= 1; offsetZ++) {
                    BlockPos pos = basePos.add(offsetX, offsetY, offsetZ);
                    IBlockState state = minecraft.theWorld.getBlockState(pos);
                    Block block = state.getBlock();
                    AxisAlignedBB box = block.getCollisionBoundingBox(minecraft.theWorld, pos, state);
                    if (containsAnchor(box, x, y, z, epsilon)) {
                        resolvedY = Math.max(resolvedY, box.maxY);
                    }
                }
            }
        }

        // Also handle clickable NPCs and other entities whose bounding box contains the anchor.
        AxisAlignedBB anchorBounds = new AxisAlignedBB(
                x - epsilon, y - epsilon, z - epsilon,
                x + epsilon, y + epsilon, z + epsilon
        );
        List<Entity> entities = minecraft.theWorld.getEntitiesWithinAABBExcludingEntity(null, anchorBounds);
        for (Entity entity : entities) {
            if (entity == null) {
                continue;
            }
            AxisAlignedBB box = entity.getEntityBoundingBox();
            if (containsAnchor(box, x, y, z, epsilon)) {
                resolvedY = Math.max(resolvedY, box.maxY);
            }
        }

        return resolvedY;
    }

    private static boolean containsAnchor(AxisAlignedBB box, double x, double y, double z,
                                          double epsilon) {
        return box != null
                && x >= box.minX - epsilon && x <= box.maxX + epsilon
                && y >= box.minY - epsilon && y < box.maxY - epsilon
                && z >= box.minZ - epsilon && z <= box.maxZ + epsilon;
    }

    private static void drawBackground(int textWidth, int yOffset) {
        GlStateManager.disableTexture2D();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos(-textWidth / 2.0D - 1.0D, yOffset - 1.0D, 0.0D)
                .color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
        worldRenderer.pos(-textWidth / 2.0D - 1.0D, yOffset + 8.0D, 0.0D)
                .color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
        worldRenderer.pos(textWidth / 2.0D + 1.0D, yOffset + 8.0D, 0.0D)
                .color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
        worldRenderer.pos(textWidth / 2.0D + 1.0D, yOffset - 1.0D, 0.0D)
                .color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
        tessellator.draw();
        GlStateManager.enableTexture2D();
    }

    private static String toLegacyText(String json) {
        if (json == null || json.trim().isEmpty()) {
            return null;
        }
        try {
            StringBuilder output = new StringBuilder();
            appendComponent(new JsonParser().parse(json), output, TextStyle.DEFAULT);
            return output.toString();
        } catch (RuntimeException exception) {
            return json;
        }
    }

    private static void appendComponent(JsonElement element, StringBuilder output, TextStyle inherited) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonPrimitive()) {
            appendFormatting(output, inherited);
            output.append(element.getAsString());
            return;
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            for (JsonElement child : array) {
                appendComponent(child, output, inherited);
            }
            return;
        }
        if (!element.isJsonObject()) {
            return;
        }

        JsonObject object = element.getAsJsonObject();
        TextStyle style = TextStyle.fromJson(object, inherited);
        appendFormatting(output, style);
        if (object.has("text") && object.get("text").isJsonPrimitive()) {
            output.append(object.get("text").getAsString());
        } else if (object.has("translate") && object.get("translate").isJsonPrimitive()) {
            output.append(object.get("translate").getAsString());
        }
        if (object.has("with")) {
            appendComponent(object.get("with"), output, style);
        }
        if (object.has("extra")) {
            appendComponent(object.get("extra"), output, style);
        }
    }

    private static void appendFormatting(StringBuilder output, TextStyle style) {
        output.append('\u00a7').append('r');
        if (style.colorCode != null) output.append('\u00a7').append(style.colorCode.charValue());
        if (style.bold) output.append('\u00a7').append('l');
        if (style.strikethrough) output.append('\u00a7').append('m');
        if (style.underlined) output.append('\u00a7').append('n');
        if (style.italic) output.append('\u00a7').append('o');
    }

    private static final class TextStyle {
        private static final TextStyle DEFAULT = new TextStyle(null, false, false, false, false);
        private final Character colorCode;
        private final boolean bold;
        private final boolean strikethrough;
        private final boolean underlined;
        private final boolean italic;

        private TextStyle(Character colorCode, boolean bold, boolean strikethrough,
                          boolean underlined, boolean italic) {
            this.colorCode = colorCode;
            this.bold = bold;
            this.strikethrough = strikethrough;
            this.underlined = underlined;
            this.italic = italic;
        }

        private static TextStyle fromJson(JsonObject object, TextStyle inherited) {
            Character color = inherited.colorCode;
            if (object.has("color") && object.get("color").isJsonPrimitive()) {
                String value = object.get("color").getAsString();
                if ("reset".equalsIgnoreCase(value)) {
                    return DEFAULT;
                }
                Character parsed = colorCode(value);
                if (parsed != null) color = parsed;
            }
            return new TextStyle(color,
                    readBoolean(object, "bold", inherited.bold),
                    readBoolean(object, "strikethrough", inherited.strikethrough),
                    readBoolean(object, "underlined", inherited.underlined),
                    readBoolean(object, "italic", inherited.italic));
        }

        private static boolean readBoolean(JsonObject object, String key, boolean inherited) {
            return object.has(key) && object.get(key).isJsonPrimitive()
                    ? object.get(key).getAsBoolean() : inherited;
        }
    }

    private static Character colorCode(String color) {
        if (color == null) return null;
        String normalized = color.toLowerCase(Locale.ROOT);
        String[] names = {"black", "dark_blue", "dark_green", "dark_aqua", "dark_red",
                "dark_purple", "gold", "gray", "dark_gray", "blue", "green", "aqua",
                "red", "light_purple", "yellow", "white"};
        char[] codes = "0123456789abcdef".toCharArray();
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(normalized)) return codes[i];
        }
        if (normalized.matches("#[0-9a-f]{6}")) {
            try {
                return nearestMinecraftColor(Integer.parseInt(normalized.substring(1), 16));
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    private static char nearestMinecraftColor(int rgb) {
        final int[] palette = {
                0x000000, 0x0000AA, 0x00AA00, 0x00AAAA,
                0xAA0000, 0xAA00AA, 0xFFAA00, 0xAAAAAA,
                0x555555, 0x5555FF, 0x55FF55, 0x55FFFF,
                0xFF5555, 0xFF55FF, 0xFFFF55, 0xFFFFFF
        };
        char[] codes = "0123456789abcdef".toCharArray();
        int red = (rgb >> 16) & 0xFF;
        int green = (rgb >> 8) & 0xFF;
        int blue = rgb & 0xFF;
        long bestDistance = Long.MAX_VALUE;
        char bestCode = 'f';
        for (int i = 0; i < palette.length; i++) {
            int candidateRed = (palette[i] >> 16) & 0xFF;
            int candidateGreen = (palette[i] >> 8) & 0xFF;
            int candidateBlue = palette[i] & 0xFF;
            long dr = red - candidateRed;
            long dg = green - candidateGreen;
            long db = blue - candidateBlue;
            long distance = dr * dr + dg * dg + db * db;
            if (distance < bestDistance) {
                bestDistance = distance;
                bestCode = codes[i];
            }
        }
        return bestCode;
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
