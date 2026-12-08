// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.alpharip.staffmod.config.AlphaClientConfig;
import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

/**
 * Renders server-provided Apollo nametag lines, replacing the vanilla player
 * name when Apollo supplies a custom nametag.
 */
public final class ApolloNametagRenderer {
    private static final FloatBuffer COLOR_BUFFER = BufferUtils.createFloatBuffer(16);
    // A player can reach more than one render callback in a frame. Keep only
    // the latest position per UUID so the same Apollo label is never drawn twice.
    private static final Map<UUID, PendingNametag> PENDING =
            new LinkedHashMap<UUID, PendingNametag>();

    public ApolloNametagRenderer() {
    }

    /**
     * Collects Apollo labels during the per-entity vanilla nametag hook.
     * Actual drawing is deferred until RenderWorldLastEvent, after every
     * entity model has populated the depth buffer for this world pass.
     */
    public static void render(RenderManager renderManager, Entity entity, String vanillaName,
                              double x, double y, double z) {
        queueNametag(renderManager, entity, vanillaName, x, y, z, false);
    }

    /**
     * Queues the local player's complete Apollo nametag while its world model
     * is visible in third-person (F5) view.
     */
    private static void renderLocalThirdPerson(RenderManager renderManager, EntityPlayer player,
                                               String vanillaName, double x, double y, double z) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.gameSettings == null
                || minecraft.gameSettings.thirdPersonView == 0 || player != minecraft.thePlayer) {
            return;
        }
        queueNametag(renderManager, player, vanillaName, x, y, z, true);
    }

    private static boolean isApolloNametagEnabledFor(Entity entity) {
        if (entity == null) {
            return false;
        }

        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft != null && entity == minecraft.thePlayer) {
            AlphaModule nameViewer = AlphaModuleRegistry.find("name-viewer");
            return AlphaClientConfig.isApolloNametagsEnabled()
                    && nameViewer != null && nameViewer.isUnlocked() && nameViewer.isEnabled();
        }

        AlphaModule factionNametags = AlphaModuleRegistry.find("faction-nametags");
        return factionNametags != null && factionNametags.isImplemented()
                && factionNametags.isEnabled();
    }

    private static void queueNametag(RenderManager renderManager, Entity entity, String vanillaName,
                                     double x, double y, double z, boolean allowInvisible) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (!isApolloNametagEnabledFor(entity)
                || renderManager == null || minecraft == null || minecraft.theWorld == null
                || minecraft.fontRendererObj == null || !(entity instanceof EntityPlayer)
                || (entity.isInvisible() && !allowInvisible)
                || ApolloNametagCache.get(entity.getUniqueID()).isEmpty()) {
            return;
        }

        synchronized (PENDING) {
            PENDING.put(entity.getUniqueID(), new PendingNametag(renderManager, entity, vanillaName,
                    x, y, z, allowInvisible));
        }
    }

    @SubscribeEvent
    public void onRenderWorldLast(RenderWorldLastEvent event) {
        List<PendingNametag> frameNametags;
        synchronized (PENDING) {
            if (PENDING.isEmpty()) {
                return;
            }
            frameNametags = new ArrayList<PendingNametag>(PENDING.values());
            PENDING.clear();
        }

        for (PendingNametag nametag : frameNametags) {
            try {
                renderNow(nametag.renderManager, nametag.entity, nametag.vanillaName,
                        nametag.x, nametag.y, nametag.z, nametag.allowInvisible);
            } catch (RuntimeException exception) {
                System.err.println("[AlphaClient] Deferred Apollo nametag rendering failed:");
                exception.printStackTrace();
            }
        }
    }

    /**
     * Sneaking can bypass the vanilla living-label hook on some player render
     * paths. Queue Apollo text from the player post-render event so it remains
     * available while the player is shifting.
     */
    @SubscribeEvent
    public void onRenderPlayerPost(RenderPlayerEvent.Post event) {
        if (event == null || event.entityPlayer == null || event.renderer == null) {
            return;
        }

        Entity player = event.entityPlayer;
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null) {
            return;
        }

        if (player == minecraft.thePlayer) {
            renderLocalThirdPerson(event.renderer.getRenderManager(), event.entityPlayer,
                    event.entityPlayer.getDisplayName().getFormattedText(),
                    event.x, event.y, event.z);
            return;
        }

        if (!player.isSneaking()) {
            return;
        }

        render(event.renderer.getRenderManager(), player,
                event.entityPlayer.getDisplayName().getFormattedText(),
                event.x, event.y, event.z);
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        synchronized (PENDING) {
            PENDING.clear();
        }
    }

    private static void renderNow(RenderManager renderManager, Entity entity, String vanillaName,
                                  double x, double y, double z, boolean allowInvisible) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (!isApolloNametagEnabledFor(entity)
                || renderManager == null || minecraft == null || minecraft.theWorld == null
                || minecraft.fontRendererObj == null || !(entity instanceof EntityPlayer)) {
            return;
        }

        if (entity.isInvisible() && !allowInvisible) {
            return;
        }

        List<String> sourceLines = ApolloNametagCache.get(entity.getUniqueID());
        if (sourceLines.isEmpty()) {
            return;
        }

        List<RankedNametagLine> rankedLines = new ArrayList<RankedNametagLine>();
        EntityPlayer taggedPlayer = (EntityPlayer) entity;
        String playerName = taggedPlayer.getName();
        String displayName = stripFormatting(
                taggedPlayer.getDisplayName().getUnformattedText()).trim();

        // Apollo sends an ordered list of Adventure components, not semantic line IDs.
        // Identify known line types from their rendered content, then order them consistently.
        for (int sourceIndex = 0; sourceIndex < sourceLines.size(); sourceIndex++) {
            String jsonLine = sourceLines.get(sourceIndex);
            String text = extractText(jsonLine);
            if (text == null) {
                continue;
            }

            String plainText = stripFormatting(text).trim();
            if (plainText.isEmpty()) {
                continue;
            }

            int visibilityIndex = getApolloNametagVisibilityIndex(
                    plainText, playerName, displayName);
            if (visibilityIndex >= 0
                    && !AlphaClientConfig.isApolloNametagLineEnabled(visibilityIndex)) {
                continue;
            }

            boolean isLocalNameViewer = entity == minecraft.thePlayer;
            int displayOrder = getApolloNametagDisplayOrder(visibilityIndex);
            if (isLocalNameViewer) {
                if (isModModeLine(plainText)) {
                    // The local Name Viewer must show [Mod Mode] directly above the username.
                    displayOrder = 1;
                } else if (visibilityIndex >= 0) {
                    // Keep the existing local nametag order, shifted up to reserve
                    // the slot immediately above the username for [Mod Mode].
                    displayOrder++;
                } else {
                    displayOrder = 2;
                }
            }

            rankedLines.add(new RankedNametagLine(text.trim(), displayOrder, sourceIndex));
        }

        // The list is rendered bottom-to-top: CPS, HP, faction/DTR, username, then MS.
        // Unknown server-provided lines are retained between faction/DTR and username.
        java.util.Collections.sort(rankedLines,
                new java.util.Comparator<RankedNametagLine>() {
                    @Override
                    public int compare(RankedNametagLine left, RankedNametagLine right) {
                        if (left.displayOrder != right.displayOrder) {
                            return left.displayOrder < right.displayOrder ? -1 : 1;
                        }
                        return left.sourceIndex < right.sourceIndex ? -1
                                : (left.sourceIndex == right.sourceIndex ? 0 : 1);
                    }
                });

        List<String> displayLines = new ArrayList<String>();
        for (RankedNametagLine line : rankedLines) {
            displayLines.add(line.text);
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
        int depthFunction = GL11.glGetInteger(GL11.GL_DEPTH_FUNC);
        COLOR_BUFFER.clear();
        GL11.glGetFloat(GL11.GL_CURRENT_COLOR, COLOR_BUFFER);
        float red = COLOR_BUFFER.get(0);
        float green = COLOR_BUFFER.get(1);
        float blue = COLOR_BUFFER.get(2);
        float alpha = COLOR_BUFFER.get(3);

        boolean sneaking = entity.isSneaking();
        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(x, y + entity.height + 0.5D, z);
            GlStateManager.rotate(-renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-0.026666668F, -0.026666668F, 0.026666668F);

            if (sneaking) {
                GlStateManager.translate(0.0F, 9.374999F, 0.0F);
            }

            GlStateManager.disableLighting();
            // Keep Apollo nametags occluded by world geometry, matching vanilla nametag depth behavior.
            GlStateManager.enableDepth();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.depthMask(false);
            GlStateManager.enableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

            for (int index = 0; index < displayLines.size(); index++) {
                String line = displayLines.get(index);
                int width = minecraft.fontRendererObj.getStringWidth(line);
                // The first server line replaces the vanilla name at its baseline.
                // Each additional line is placed 10 font pixels above the previous one.
                int yOffset = -(index * 10);

                // Match vanilla 1.8.9 sneaking nametags: translucent black
                // backing (25%) and translucent white text (alpha 0x20).
                GlStateManager.depthFunc(GL11.GL_GREATER);
                if (sneaking) {
                    drawSneakingNameplateBackground(width, yOffset);
                }
                int occludedColor = (0x20 << 24) | 0x00FFFFFF;
                if (sneaking) {
                    minecraft.fontRendererObj.drawString(
                            line, -width / 2, yOffset, occludedColor
                    );
                } else {
                    minecraft.fontRendererObj.drawStringWithShadow(
                            line, -width / 2, yOffset, occludedColor
                    );
                }

                // Draw the unobstructed part using vanilla's normal depth test.
                GlStateManager.depthFunc(depthFunction);
                if (sneaking) {
                    drawSneakingNameplateBackground(width, yOffset);
                    minecraft.fontRendererObj.drawString(
                            line, -width / 2, yOffset, occludedColor
                    );
                } else {
                    int visibleColor = 0xFFFFFFFF;
                    minecraft.fontRendererObj.drawStringWithShadow(
                            line, -width / 2, yOffset, visibleColor
                    );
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

    /**
     * Draws the same 25%-opaque black backing used by vanilla's 1.8.9
     * sneaking nametag, centered behind one Apollo line.
     */
    private static void drawSneakingNameplateBackground(int textWidth, int yOffset) {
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

    private static final class PendingNametag {
        private final RenderManager renderManager;
        private final Entity entity;
        private final String vanillaName;
        private final double x;
        private final double y;
        private final double z;
        private final boolean allowInvisible;

        private PendingNametag(RenderManager renderManager, Entity entity, String vanillaName,
                               double x, double y, double z, boolean allowInvisible) {
            this.renderManager = renderManager;
            this.entity = entity;
            this.vanillaName = vanillaName;
            this.x = x;
            this.y = y;
            this.z = z;
            this.allowInvisible = allowInvisible;
        }
    }

    private static String extractText(String json) {
        if (json == null || json.trim().isEmpty()) {
            return null;
        }

        try {
            JsonElement root = new JsonParser().parse(json);
            StringBuilder output = new StringBuilder();
            appendComponent(root, output, TextStyle.DEFAULT);
            return output.toString();
        } catch (RuntimeException exception) {
            return json;
        }
    }

    /**
     * Converts Adventure JSON styling into legacy formatting understood by
     * Minecraft 1.8.9's FontRenderer. Hex colors are mapped to the nearest
     * color in Minecraft's 16-color chat palette.
     */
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
        if (style.colorCode != null) {
            output.append('\u00a7').append(style.colorCode.charValue());
        }
        if (style.obfuscated) output.append('\u00a7').append('k');
        if (style.bold) output.append('\u00a7').append('l');
        if (style.strikethrough) output.append('\u00a7').append('m');
        if (style.underlined) output.append('\u00a7').append('n');
        if (style.italic) output.append('\u00a7').append('o');
    }

    private static final class TextStyle {
        private static final TextStyle DEFAULT = new TextStyle(null, false, false, false, false, false);
        private final Character colorCode;
        private final boolean obfuscated;
        private final boolean bold;
        private final boolean strikethrough;
        private final boolean underlined;
        private final boolean italic;

        private TextStyle(Character colorCode, boolean obfuscated, boolean bold,
                          boolean strikethrough, boolean underlined, boolean italic) {
            this.colorCode = colorCode;
            this.obfuscated = obfuscated;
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
                    readBoolean(object, "obfuscated", inherited.obfuscated),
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
        String normalized = color.toLowerCase(java.util.Locale.ROOT);
        String[] names = {"black", "dark_blue", "dark_green", "dark_aqua", "dark_red",
                "dark_purple", "gold", "gray", "dark_gray", "blue", "green", "aqua",
                "red", "light_purple", "yellow", "white"};
        char[] codes = "0123456789abcdef".toCharArray();
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(normalized)) return codes[i];
        }

        if (normalized.matches("#[0-9a-f]{6}")) {
            try {
                int rgb = Integer.parseInt(normalized.substring(1), 16);
                return nearestMinecraftColor(rgb);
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

    private static boolean isModModeLine(String value) {
        if (value == null) {
            return false;
        }
        String normalized = stripFormatting(value).trim()
                .toLowerCase(java.util.Locale.ROOT);
        return normalized.equals("[mod mode]") || normalized.equals("mod mode");
    }

    /**
     * Returns the existing settings index for a semantically identified Apollo line.
     * Unknown lines return -1 and remain visible without being tied to a toggle.
     */
    private static int getApolloNametagVisibilityIndex(String value,
                                                        String playerName,
                                                        String displayName) {
        String normalized = value == null ? "" : value.toLowerCase(java.util.Locale.ROOT);
        String normalizedPlayer = playerName == null ? "" : playerName.toLowerCase(java.util.Locale.ROOT);
        String normalizedDisplay = displayName == null ? "" : displayName.toLowerCase(java.util.Locale.ROOT);

        if ((!normalizedPlayer.isEmpty() && normalized.contains(normalizedPlayer))
                || (!normalizedDisplay.isEmpty() && normalized.equals(normalizedDisplay))) {
            return 0; // Player Name
        }
        if (isPingLine(value)) {
            return 4; // MS
        }
        if (normalized.matches("(?s).*(\\bcps\\b|\\bclicks?\\b).*")) {
            return 3; // CPS
        }
        if (normalized.matches("(?s).*(\\bhp\\b|\\bhealth\\b).*")
                || value.indexOf(0x2764) >= 0
                || value.indexOf(0x2665) >= 0
                || value.indexOf(0x2661) >= 0) {
            return 2; // HP
        }
        if (normalized.matches("(?s).*(\\bdtr\\b|\\bfaction\\b).*")) {
            return 1; // Faction / DTR
        }
        return -1;
    }

    /**
     * Rendering starts at the bottom baseline and places higher list indexes
     * above it. These values therefore produce this visual order, top to bottom:
     * MS (when present), CPS, HP, Faction / DTR, Username.
     */
    private static int getApolloNametagDisplayOrder(int visibilityIndex) {
        switch (visibilityIndex) {
            case 4: return 5; // MS — top, when supplied
            case 3: return 4; // CPS
            case 2: return 3; // HP
            case 1: return 2; // Faction / DTR
            case 0: return 0; // Username — bottom
            default: return 1; // Keep unrecognized server lines between faction and username.
        }
    }

    private static final class RankedNametagLine {
        private final String text;
        private final int displayOrder;
        private final int sourceIndex;

        private RankedNametagLine(String text, int displayOrder, int sourceIndex) {
            this.text = text;
            this.displayOrder = displayOrder;
            this.sourceIndex = sourceIndex;
        }
    }

    /**
     * Apollo ping nametag text contains a numeric latency followed by the ms unit.
     * The ping value comes before "ms"; it is not an [MS...] prefix.
     */
    private static boolean isPingLine(String value) {
        return value != null && value.matches("(?i).*\\d+\\s*ms\\b.*");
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
