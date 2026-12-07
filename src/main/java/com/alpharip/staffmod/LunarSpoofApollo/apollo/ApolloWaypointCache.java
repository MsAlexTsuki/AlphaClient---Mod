// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.alpharip.staffmod.waypoints.StaffWaypoint;
import com.alpharip.staffmod.waypoints.ServerWaypointIntegration;
import com.alpharip.staffmod.waypoints.WaypointManager;
import com.alpharip.staffmod.waypoints.WaypointSettings;
import com.google.protobuf.Descriptors;
import com.google.protobuf.Message;
import com.lunarclient.apollo.waypoint.v1.DisplayWaypointMessage;
import net.minecraft.client.Minecraft;

/**
 * Adapter from Apollo waypoint packets into the existing AlphaWaypoint manager.
 * It contains no waypoint storage or rendering of its own.
 */
public final class ApolloWaypointCache {
    private ApolloWaypointCache() {
    }

    public static void put(DisplayWaypointMessage message) {
        if (message == null || message.getName().trim().isEmpty() || !message.hasLocation()) {
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (mc == null || mc.thePlayer == null || mc.theWorld == null) {
            return;
        }

        String apolloWorldName = message.getLocation().getWorld().trim();
        if (apolloWorldName.isEmpty()) {
            return;
        }

        StaffWaypoint waypoint = new StaffWaypoint(
                message.getName(),
                ServerWaypointIntegration.currentServerKey(mc),
                mc.thePlayer.dimension,
                message.getLocation().getX(),
                message.getLocation().getY(),
                message.getLocation().getZ()
        );
        waypoint.setId("apollo:" + message.getName());
        waypoint.setWorldKey("apollo-world:" + apolloWorldName);
        waypoint.setApolloWorldName(apolloWorldName);
        waypoint.setCategory("Apollo");
        waypoint.setProfileId(WaypointSettings.getString("activeProfile", "default"));
        int color = message.hasColor() ? message.getColor().getColor() : 0xFFFFC83D;
        waypoint.setColor(color);
        waypoint.setBeamColor(color);

        Message style = readMessage(message, "style");
        waypoint.configureApollo(
                readBoolean(message, "prevent_removal", false),
                readBoolean(message, "show_beam", true),
                readBoolean(message, "highlight_block", true),
                readBoolean(style, "show_text", true),
                readBoolean(style, "show_distance", true),
                readBoolean(style, "show_icons", false),
                readBoolean(style, "text_shadow", false),
                readBoolean(style, "box_borders", true),
                readFloat(style, "label_scale", 1.0F),
                readFloat(style, "box_padding", 4.0F)
        );
        waypoint.setVisible(!message.getHidden());
        WaypointManager.getInstance().upsertApolloWaypoint(waypoint);
    }

    public static void setCurrentWorld(String worldName) {
        WaypointManager.getInstance().setActiveApolloWorld(worldName);
    }

    public static void remove(String name) {
        withCurrentWorld((server, world) ->
                WaypointManager.getInstance().removeApolloWaypoint(name, server, world));
    }

    public static void show(String name) {
        withCurrentWorld((server, world) ->
                WaypointManager.getInstance().setApolloWaypointVisible(name, server, world, true));
    }

    public static void hide(String name) {
        withCurrentWorld((server, world) ->
                WaypointManager.getInstance().setApolloWaypointVisible(name, server, world, false));
    }

    private static void withCurrentWorld(WorldAction action) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc == null || mc.thePlayer == null || mc.theWorld == null) return;
        String worldName = WaypointManager.getInstance().getActiveApolloWorldName();
        if (worldName.isEmpty()) return;
        action.accept(ServerWaypointIntegration.currentServerKey(mc), worldName);
    }

    private interface WorldAction {
        void accept(String server, String world);
    }

    public static void clear() {
        WaypointManager.getInstance().resetCurrentApolloWaypoints();
    }

    public static void clearAll() {
        WaypointManager.getInstance().resetApolloWaypoints();
    }

    private static Message readMessage(Message message, String fieldName) {
        if (message == null) return null;
        Descriptors.FieldDescriptor field = message.getDescriptorForType().findFieldByName(fieldName);
        if (field == null || field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE
                || !message.getAllFields().containsKey(field)) return null;
        Object value = message.getField(field);
        return value instanceof Message ? (Message) value : null;
    }

    private static boolean readBoolean(Message message, String fieldName, boolean fallback) {
        if (message == null) return fallback;
        Descriptors.FieldDescriptor field = message.getDescriptorForType().findFieldByName(fieldName);
        if (field == null || field.getJavaType() != Descriptors.FieldDescriptor.JavaType.BOOLEAN
                || !message.getAllFields().containsKey(field)) return fallback;
        Object value = message.getField(field);
        return value instanceof Boolean ? (Boolean) value : fallback;
    }

    private static float readFloat(Message message, String fieldName, float fallback) {
        if (message == null) return fallback;
        Descriptors.FieldDescriptor field = message.getDescriptorForType().findFieldByName(fieldName);
        if (field == null || !message.getAllFields().containsKey(field)) return fallback;
        Descriptors.FieldDescriptor.JavaType type = field.getJavaType();
        if (type != Descriptors.FieldDescriptor.JavaType.FLOAT
                && type != Descriptors.FieldDescriptor.JavaType.DOUBLE) return fallback;
        Object value = message.getField(field);
        return value instanceof Number ? ((Number) value).floatValue() : fallback;
    }
}
