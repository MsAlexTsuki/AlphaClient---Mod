// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.google.protobuf.Descriptors;
import com.google.protobuf.Message;
import com.lunarclient.apollo.waypoint.v1.DisplayWaypointMessage;
import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

/**
 * Renders server-provided Apollo waypoints in the Minecraft world.
 * It does not read from or write to AlphaClient's persistent local waypoint store.
 */
public final class ApolloWaypointRenderer {
    private static final FloatBuffer PROJECTION_BUFFER = BufferUtils.createFloatBuffer(16);

    @SubscribeEvent
    public void onRenderWorldLast(RenderWorldLastEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (event == null || mc == null || mc.thePlayer == null || mc.theWorld == null
                || mc.fontRendererObj == null) {
            return;
        }

        List<ApolloWaypointCache.Entry> entries = ApolloWaypointCache.snapshot();
        if (entries.isEmpty()) {
            return;
        }

        RenderManager renderManager = mc.getRenderManager();
        boolean blendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        boolean depthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        boolean lightingEnabled = GL11.glIsEnabled(GL11.GL_LIGHTING);
        boolean textureEnabled = GL11.glIsEnabled(GL11.GL_TEXTURE_2D);
        boolean cullingEnabled = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        int depthFunction = GL11.glGetInteger(GL11.GL_DEPTH_FUNC);
        int blendSrcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
        int blendDstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
        int blendSrcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
        int blendDstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);
        FloatBuffer previousColor = BufferUtils.createFloatBuffer(4);
        GL11.glGetFloat(GL11.GL_CURRENT_COLOR, previousColor);
        float red = previousColor.get(0);
        float green = previousColor.get(1);
        float blue = previousColor.get(2);
        float alpha = previousColor.get(3);
        FloatBuffer previousLineWidth = BufferUtils.createFloatBuffer(1);
        GL11.glGetFloat(GL11.GL_LINE_WIDTH, previousLineWidth);
        float lineWidth = previousLineWidth.get(0);

        GlStateManager.pushMatrix();
        try {
            GlStateManager.disableLighting();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.enableDepth();
            GlStateManager.depthFunc(GL11.GL_LEQUAL);
            GlStateManager.depthMask(false);

            int previousProjectionMode = beginExtendedProjection();
            try {
                for (ApolloWaypointCache.Entry entry : entries) {
                    if (entry == null || entry.isHidden()) {
                        continue;
                    }

                    DisplayWaypointMessage waypoint = entry.getMessage();
                    if (waypoint == null || !waypoint.hasLocation()) {
                        continue;
                    }

                    String waypointWorld = waypoint.getLocation().getWorld();
                    if (!belongsToCurrentWorld(waypointWorld, mc)) {
                        continue;
                    }

                    double x = waypoint.getLocation().getX() + 0.5D;
                    double y = waypoint.getLocation().getY();
                    double z = waypoint.getLocation().getZ() + 0.5D;
                    double dx = x - renderManager.viewerPosX;
                    double dy = y - renderManager.viewerPosY;
                    double dz = z - renderManager.viewerPosZ;
                    double playerDx = x - mc.thePlayer.posX;
                    double playerDy = y - mc.thePlayer.posY;
                    double playerDz = z - mc.thePlayer.posZ;
                    double distance = Math.sqrt(playerDx * playerDx + playerDy * playerDy
                            + playerDz * playerDz);

                    if (distance > 4096.0D) {
                        continue;
                    }

                    int color = waypoint.hasColor()
                            ? (0xFF000000 | (waypoint.getColor().getColor() & 0xFFFFFF))
                            : 0xFFFFC83D;
                    float r = ((color >> 16) & 255) / 255.0F;
                    float g = ((color >> 8) & 255) / 255.0F;
                    float b = (color & 255) / 255.0F;

                    if (readBoolean(waypoint, "show_beam", true)) {
                        drawBeam(dx, dy, dz, Math.min(64.0D, Math.max(16.0D, distance * 0.12D)), r, g, b);
                    }
                    if (readBoolean(waypoint, "highlight_block", true)) {
                        float outlineWidth = readFloat(waypoint, "highlight_block_line_width", 2.0F);
                        if (outlineWidth <= 0.0F) {
                            outlineWidth = 2.0F;
                        }
                        drawBlockOutline(dx, dy, dz, r, g, b, outlineWidth);
                    }

                    Message style = readMessage(waypoint, "style");
                    if (readBoolean(style, "show_text", true)) {
                        boolean showDistance = readBoolean(style, "show_distance", true);
                        boolean showIcons = readBoolean(style, "show_icons", false);
                        boolean textShadow = readBoolean(style, "text_shadow", false);
                        boolean boxBorders = readBoolean(style, "box_borders", true);
                        float labelScale = clamp(readFloat(style, "label_scale", 1.0F), 0.1F, 2.0F);
                        float boxPadding = clamp(readFloat(style, "box_padding", 4.0F), 1.0F, 8.0F);
                        drawLabel(mc, renderManager, waypoint.getName(), showDistance, showIcons,
                                textShadow, boxBorders, labelScale, boxPadding,
                                distance, dx, dy, dz, color);
                    }
                }
            } finally {
                endExtendedProjection(previousProjectionMode);
            }
        } finally {
            GlStateManager.popMatrix();
            GlStateManager.depthMask(depthMask);
            GlStateManager.depthFunc(depthFunction);
            restoreCapability(GL11.GL_DEPTH_TEST, depthEnabled);
            restoreCapability(GL11.GL_LIGHTING, lightingEnabled);
            restoreCapability(GL11.GL_TEXTURE_2D, textureEnabled);
            restoreCapability(GL11.GL_BLEND, blendEnabled);
            if (cullingEnabled) GL11.glEnable(GL11.GL_CULL_FACE);
            else GL11.glDisable(GL11.GL_CULL_FACE);
            GlStateManager.tryBlendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);
            GL11.glLineWidth(lineWidth);
            GlStateManager.color(red, green, blue, alpha);
        }
    }

    /**
     * In singleplayer, Minecraft exposes the save's world name. On remote 1.8.9
     * worlds it exposes only "MpServer", so the active server session is the
     * available scope and the server is expected to send that player's waypoints.
     */
    private static boolean belongsToCurrentWorld(String waypointWorld, Minecraft mc) {
        if (waypointWorld == null || waypointWorld.trim().isEmpty()) {
            return true;
        }
        if (mc.getCurrentServerData() != null || mc.isIntegratedServerRunning()) {
            String clientWorld = mc.theWorld.getWorldInfo() == null
                    ? "" : mc.theWorld.getWorldInfo().getWorldName();
            return "MpServer".equals(clientWorld) || waypointWorld.equals(clientWorld);
        }
        return true;
    }

    private static void drawBeam(double x, double y, double z, double height,
                                 float red, float green, float blue) {
        final double radius = 0.105D;
        final int segments = 32;
        boolean cullingEnabled = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glColor4f(red, green, blue, 0.62F);
        GL11.glBegin(GL11.GL_QUAD_STRIP);
        for (int i = 0; i <= segments; i++) {
            double angle = Math.PI * 2.0D * i / segments;
            double offsetX = Math.cos(angle) * radius;
            double offsetZ = Math.sin(angle) * radius;
            GL11.glVertex3d(x + offsetX, y, z + offsetZ);
            GL11.glVertex3d(x + offsetX, y + height, z + offsetZ);
        }
        GL11.glEnd();
        if (cullingEnabled) GL11.glEnable(GL11.GL_CULL_FACE);
        GlStateManager.enableTexture2D();
    }

    private static void drawBlockOutline(double x, double y, double z,
                                         float red, float green, float blue, float width) {
        double x0 = x - 0.5D, x1 = x + 0.5D;
        double y0 = y, y1 = y + 1.0D;
        double z0 = z - 0.5D, z1 = z + 0.5D;
        GlStateManager.disableTexture2D();
        GlStateManager.enableDepth();
        GlStateManager.depthMask(false);
        GL11.glLineWidth(width);
        GL11.glColor4f(red, green, blue, 0.95F);
        GL11.glBegin(GL11.GL_LINES);
        // Bottom face
        vertex(x0, y0, z0); vertex(x1, y0, z0);
        vertex(x1, y0, z0); vertex(x1, y0, z1);
        vertex(x1, y0, z1); vertex(x0, y0, z1);
        vertex(x0, y0, z1); vertex(x0, y0, z0);
        // Top face
        vertex(x0, y1, z0); vertex(x1, y1, z0);
        vertex(x1, y1, z0); vertex(x1, y1, z1);
        vertex(x1, y1, z1); vertex(x0, y1, z1);
        vertex(x0, y1, z1); vertex(x0, y1, z0);
        // Vertical edges
        vertex(x0, y0, z0); vertex(x0, y1, z0);
        vertex(x1, y0, z0); vertex(x1, y1, z0);
        vertex(x1, y0, z1); vertex(x1, y1, z1);
        vertex(x0, y0, z1); vertex(x0, y1, z1);
        GL11.glEnd();
        GL11.glLineWidth(1.0F);
        GlStateManager.enableTexture2D();
    }

    private static void vertex(double x, double y, double z) {
        GL11.glVertex3d(x, y, z);
    }

    private static void drawLabel(Minecraft mc, RenderManager renderManager, String name,
                                  boolean showDistance, boolean showIcons, boolean textShadow,
                                  boolean boxBorders, float labelScale, float boxPadding,
                                  double distance, double x, double y, double z, int color) {
        String safeName = name == null ? "" : name;
        String label = (showIcons ? "\u25c6 " : "") + safeName;
        String distanceText = Math.round(distance) + "m";
        String display = showDistance ? label + "  " + distanceText : label;
        int textWidth = mc.fontRendererObj.getStringWidth(display);
        int padding = Math.round(boxPadding);
        int boxWidth = textWidth + padding * 2;
        int boxHeight = mc.fontRendererObj.FONT_HEIGHT + padding * 2;

        GlStateManager.pushMatrix();
        try {
            GlStateManager.translate(x, y + 2.0D, z);
            GlStateManager.rotate(-renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-0.035F * labelScale, -0.035F * labelScale, 0.035F * labelScale);
            GlStateManager.disableLighting();
            GlStateManager.enableDepth();
            GlStateManager.depthMask(false);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.disableTexture2D();
            GL11.glColor4f(0.025F, 0.032F, 0.048F, 0.88F);
            GL11.glBegin(GL11.GL_QUADS);
            GL11.glVertex3d(-boxWidth / 2.0D, -padding, 0.0D);
            GL11.glVertex3d(boxWidth / 2.0D, -padding, 0.0D);
            GL11.glVertex3d(boxWidth / 2.0D, boxHeight - padding, 0.0D);
            GL11.glVertex3d(-boxWidth / 2.0D, boxHeight - padding, 0.0D);
            GL11.glEnd();

            if (boxBorders) {
                GL11.glLineWidth(1.5F);
                GL11.glColor4f(((color >> 16) & 255) / 255.0F,
                        ((color >> 8) & 255) / 255.0F, (color & 255) / 255.0F, 0.95F);
                GL11.glBegin(GL11.GL_LINE_LOOP);
                GL11.glVertex3d(-boxWidth / 2.0D, -padding, 0.001D);
                GL11.glVertex3d(boxWidth / 2.0D, -padding, 0.001D);
                GL11.glVertex3d(boxWidth / 2.0D, boxHeight - padding, 0.001D);
                GL11.glVertex3d(-boxWidth / 2.0D, boxHeight - padding, 0.001D);
                GL11.glEnd();
                GL11.glLineWidth(1.0F);
            }

            GlStateManager.enableTexture2D();
            int textColor = color | 0xFF000000;
            int textX = -textWidth / 2;
            int textY = 0;
            if (textShadow) {
                mc.fontRendererObj.drawStringWithShadow(display, textX, textY, textColor);
            } else {
                mc.fontRendererObj.drawString(display, textX, textY, textColor);
            }
        } finally {
            GlStateManager.depthMask(false);
            GlStateManager.enableDepth();
            GlStateManager.enableLighting();
            GlStateManager.enableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
        }
    }

    private static Message readMessage(Message message, String fieldName) {
        if (message == null) {
            return null;
        }
        Descriptors.FieldDescriptor field = message.getDescriptorForType().findFieldByName(fieldName);
        if (field == null || field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE
                || !message.hasField(field)) {
            return null;
        }
        Object value = message.getField(field);
        return value instanceof Message ? (Message) value : null;
    }

    private static boolean readBoolean(Message message, String fieldName, boolean fallback) {
        if (message == null) {
            return fallback;
        }
        Descriptors.FieldDescriptor field = message.getDescriptorForType().findFieldByName(fieldName);
        if (field == null || field.getJavaType() != Descriptors.FieldDescriptor.JavaType.BOOLEAN) {
            return fallback;
        }
        if (!message.getAllFields().containsKey(field)) {
            return fallback;
        }
        Object value = message.getField(field);
        return value instanceof Boolean ? (Boolean) value : fallback;
    }

    private static float readFloat(Message message, String fieldName, float fallback) {
        if (message == null) {
            return fallback;
        }
        Descriptors.FieldDescriptor field = message.getDescriptorForType().findFieldByName(fieldName);
        if (field == null || (field.getJavaType() != Descriptors.FieldDescriptor.JavaType.FLOAT
                && field.getJavaType() != Descriptors.FieldDescriptor.JavaType.DOUBLE)) {
            return fallback;
        }
        if (!message.getAllFields().containsKey(field)) {
            return fallback;
        }
        Object value = message.getField(field);
        return value instanceof Number ? ((Number) value).floatValue() : fallback;
    }

    private static float clamp(float value, float minimum, float maximum) {
        return Math.max(minimum, Math.min(maximum, value));
    }

    private static int beginExtendedProjection() {
        int previousMatrixMode = GL11.glGetInteger(GL11.GL_MATRIX_MODE);
        PROJECTION_BUFFER.clear();
        GL11.glGetFloat(GL11.GL_PROJECTION_MATRIX, PROJECTION_BUFFER);
        float projectionA = PROJECTION_BUFFER.get(10);
        float projectionB = PROJECTION_BUFFER.get(14);
        float nearPlane = projectionB / (projectionA - 1.0F);
        if (nearPlane <= 0.0F || nearPlane >= 4096.0F) {
            GL11.glMatrixMode(previousMatrixMode);
            return -1;
        }

        float farPlane = 4096.0F;
        PROJECTION_BUFFER.put(10, -(farPlane + nearPlane) / (farPlane - nearPlane));
        PROJECTION_BUFFER.put(14, -(2.0F * farPlane * nearPlane) / (farPlane - nearPlane));
        PROJECTION_BUFFER.rewind();
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glPushMatrix();
        GL11.glLoadMatrix(PROJECTION_BUFFER);
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        return previousMatrixMode;
    }

    private static void endExtendedProjection(int previousMatrixMode) {
        if (previousMatrixMode < 0) {
            return;
        }
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glPopMatrix();
        GL11.glMatrixMode(previousMatrixMode);
    }

    private static void restoreCapability(int capability, boolean enabled) {
        if (enabled) {
            switch (capability) {
                case GL11.GL_DEPTH_TEST: GlStateManager.enableDepth(); break;
                case GL11.GL_LIGHTING: GlStateManager.enableLighting(); break;
                case GL11.GL_TEXTURE_2D: GlStateManager.enableTexture2D(); break;
                case GL11.GL_BLEND: GlStateManager.enableBlend(); break;
                default: break;
            }
        } else {
            switch (capability) {
                case GL11.GL_DEPTH_TEST: GlStateManager.disableDepth(); break;
                case GL11.GL_LIGHTING: GlStateManager.disableLighting(); break;
                case GL11.GL_TEXTURE_2D: GlStateManager.disableTexture2D(); break;
                case GL11.GL_BLEND: GlStateManager.disableBlend(); break;
                default: break;
            }
        }
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        ApolloWaypointCache.clear();
    }
}
