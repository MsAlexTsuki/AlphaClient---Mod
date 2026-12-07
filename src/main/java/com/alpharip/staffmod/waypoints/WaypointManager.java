package com.alpharip.staffmod.waypoints;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.minecraft.client.Minecraft;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Central local store for waypoint records. Each record is tagged by server and dimension. */
public final class WaypointManager {
    private static final WaypointManager INSTANCE = new WaypointManager();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type LIST_TYPE = new TypeToken<ArrayList<StaffWaypoint>>() { }.getType();
    private final List<StaffWaypoint> points = new ArrayList<StaffWaypoint>();
    private final List<StaffWaypoint> apolloPoints = new ArrayList<StaffWaypoint>();
    private String selectedId = "";
    private boolean loaded;
    private boolean loadFailed;
    private RouteBetweenWaypoints route = new RouteBetweenWaypoints();
    private String activeWorldKey = "";
    private String activeApolloWorldName = "";
    private boolean activeApolloWorld;

    private WaypointManager() { }
    public static WaypointManager getInstance() { return INSTANCE; }

    public synchronized void load() {
        if (loaded) return;
        loaded = true;
        File file = getFile();
        if (!file.isFile()) return;
        Reader reader = null;
        try {
            reader = new InputStreamReader(new FileInputStream(file), "UTF-8");
            List<StaffWaypoint> saved = GSON.fromJson(reader, LIST_TYPE);
            if (saved == null) throw new IOException("Waypoint file did not contain a JSON array.");
            for (StaffWaypoint point : saved) {
                if (point == null) continue;
                point.normalize();
                if (finite(point.getX()) && finite(point.getY()) && finite(point.getZ())) points.add(point);
            }
        } catch (Exception e) {
            loadFailed = true;
            System.err.println("[AlphaClient] Could not load waypoints; saving is disabled to protect the existing file: " + e.getMessage());
        } finally { if (reader != null) try { reader.close(); } catch (IOException ignored) { } }
    }

    private File getFile() {
        Minecraft mc = Minecraft.getMinecraft();
        File base = new File(mc == null ? new File(".") : mc.mcDataDir, "config/alphaclient");
        if (!base.exists()) base.mkdirs();
        return new File(base, "waypoints.json");
    }

    private synchronized void save() {
        load();
        if (loadFailed) return;
        Writer writer = null;
        File temporary = null;
        try {
            File file = getFile();
            temporary = new File(file.getParentFile(), file.getName() + ".tmp");
            writer = new OutputStreamWriter(new FileOutputStream(temporary), "UTF-8");
            GSON.toJson(points, LIST_TYPE, writer);
            writer.close();
            writer = null;
            WaypointFileUtils.replaceAtomically(temporary,file);
        } catch (Exception e) {
            System.err.println("[AlphaClient] Could not save waypoints: " + e.getMessage());
        } finally {
            if (writer != null) try { writer.close(); } catch (IOException ignored) { }
        }
    }

    private String currentProfile() { return WaypointSettings.getString("activeProfile","default"); }

    private void ensureCurrentWorldContext() {
        String current = ServerWaypointIntegration.currentWorldKey(Minecraft.getMinecraft());
        if (!current.equals(activeWorldKey)) {
            activeWorldKey = current;
            selectedId = "";
            route.clear();
            activeApolloWorld = false;
            activeApolloWorldName = "";
        }
    }

    public synchronized StaffWaypoint add(String name, double x, double y, double z) {
        if (!finite(x) || !finite(y) || !finite(z))
            throw new IllegalArgumentException("Waypoint coordinates must be finite.");
        load();
        Minecraft mc = Minecraft.getMinecraft();
        String server = ServerWaypointIntegration.currentServerKey(mc);
        int dimension = mc != null && mc.thePlayer != null ? mc.thePlayer.dimension : 0;
        String worldKey = ServerWaypointIntegration.currentWorldKey(mc);
        if (worldKey.isEmpty()) throw new IllegalStateException("The current Minecraft world is not ready for waypoint storage.");
        StaffWaypoint point = new StaffWaypoint(name, server, dimension, x, y, z);
        point.setWorldKey(worldKey);
        point.setColor(WaypointCategoriesColors.colorFor(point.getCategory()));
        point.setIconId(WaypointSettings.getString("defaultIcon","pin"));
        point.setProfileId(currentProfile());
        points.add(point);
        save();
        return point;
    }

    public synchronized boolean addImported(StaffWaypoint incoming) {
        load();
        if (!copyImported(incoming)) return false;
        save();
        return true;
    }

    private boolean copyImported(StaffWaypoint incoming) {
        if (incoming == null || incoming.getLabel() == null || incoming.getLabel().trim().isEmpty()
                || !finite(incoming.getX()) || !finite(incoming.getY()) || !finite(incoming.getZ())) return false;
        Minecraft mc = Minecraft.getMinecraft();
        String server = ServerWaypointIntegration.currentServerKey(mc);
        String profile=currentProfile();
        String worldKey=ServerWaypointIntegration.currentWorldKey(mc);
        if(worldKey.isEmpty())return false;
        for (StaffWaypoint existing : points) {
            if (server.equals(existing.getServerKey()) && worldKey.equals(existing.getWorldKey())
                    && profile.equalsIgnoreCase(existing.getProfileId())
                    && existing.getDimensionId() == (mc.thePlayer == null ? 0 : mc.thePlayer.dimension)
                    && existing.getLabel().equalsIgnoreCase(incoming.getLabel().trim())
                    && Math.abs(existing.getX() - incoming.getX()) < 0.001D
                    && Math.abs(existing.getY() - incoming.getY()) < 0.001D
                    && Math.abs(existing.getZ() - incoming.getZ()) < 0.001D) return false;
        }
        StaffWaypoint point = new StaffWaypoint(incoming.getLabel(), server, mc.thePlayer == null ? 0 : mc.thePlayer.dimension,
                incoming.getX(), incoming.getY(), incoming.getZ());
        point.setWorldKey(worldKey);
        point.setCategory(incoming.getCategory());
        point.setColor(incoming.getColor());
        point.setBeamColor(incoming.getBeamColor());
        point.setNameColor(incoming.getNameColor());
        point.setIconId(incoming.getIconId());
        point.setDeathWaypoint(incoming.isDeathWaypoint());
        point.setFavorite(incoming.isFavorite());
        point.setVisited(incoming.isVisited());
        point.setChromaEnabled(incoming.isChromaEnabled());
        point.setVisible(incoming.isVisible());
        point.setProfileId(profile);
        points.add(point);
        return true;
    }

    private static boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }

    public synchronized List<StaffWaypoint> getAll() {
        load();
        return Collections.unmodifiableList(new ArrayList<StaffWaypoint>(points));
    }

    public synchronized List<String> getProfilesForCurrentServer() {
        load();
        Minecraft mc=Minecraft.getMinecraft();
        String server=ServerWaypointIntegration.currentServerKey(mc);
        List<String> result=new ArrayList<String>();
        result.add("default");
        for(StaffWaypoint point:points)
            if(server.equals(point.getServerKey())&&!containsIgnoreCase(result,point.getProfileId()))result.add(point.getProfileId());
        String active=currentProfile();
        if(!containsIgnoreCase(result,active))result.add(active);
        return Collections.unmodifiableList(result);
    }
    private static boolean containsIgnoreCase(List<String> values,String value) {
        for(String existing:values)if(existing.equalsIgnoreCase(value))return true;
        return false;
    }

    public synchronized List<StaffWaypoint> getForCurrentServer() {
        load();
        Minecraft mc = Minecraft.getMinecraft();
        String server = ServerWaypointIntegration.currentServerKey(mc);
        String profile = currentProfile();
        List<StaffWaypoint> result = new ArrayList<StaffWaypoint>();
        for (StaffWaypoint point : points)
            if (server.equals(point.getServerKey()) && profile.equalsIgnoreCase(point.getProfileId())) result.add(point);
        for (StaffWaypoint point : apolloPoints)
            if (server.equals(point.getServerKey())) result.add(point);
        return Collections.unmodifiableList(result);
    }

    /** Adds or replaces a server-provided waypoint in its exact AlphaWaypoint world context. */
    public synchronized void upsertApolloWaypoint(StaffWaypoint waypoint) {
        if (waypoint == null || !waypoint.isApolloManaged()) return;
        ensureCurrentWorldContext();
        activeApolloWorldName = waypoint.getApolloWorldName();
        activeApolloWorld = true;
        for (int i = apolloPoints.size() - 1; i >= 0; i--) {
            StaffWaypoint existing = apolloPoints.get(i);
            if (sameApolloWorld(existing, waypoint)
                    && existing.getLabel().equalsIgnoreCase(waypoint.getLabel())) {
                apolloPoints.set(i, waypoint);
                return;
            }
        }
        apolloPoints.add(waypoint);
    }

    private boolean sameApolloWorld(StaffWaypoint first, StaffWaypoint second) {
        return first != null && second != null
                && first.getServerKey().equals(second.getServerKey())
                && first.getWorldKey().equals(second.getWorldKey())
                && first.getDimensionId() == second.getDimensionId()
                && first.getApolloWorldName().equals(second.getApolloWorldName());
    }

    /** Removes a server-provided waypoint only from the current server/world/dimension. */
    public synchronized void removeApolloWaypoint(String name, String serverKey, String worldKey, int dimensionId) {
        ensureCurrentWorldContext();
        if (!activeApolloWorld || name == null || serverKey == null || worldKey == null) return;
        for (int i = apolloPoints.size() - 1; i >= 0; i--) {
            StaffWaypoint point = apolloPoints.get(i);
            if (serverKey.equals(point.getServerKey()) && worldKey.equals(point.getWorldKey())
                    && dimensionId == point.getDimensionId()
                    && activeApolloWorldName.equals(point.getApolloWorldName())
                    && name.equalsIgnoreCase(point.getLabel())) apolloPoints.remove(i);
        }
    }

    public synchronized void setApolloWaypointVisible(String name, String serverKey, String worldKey,
                                                       int dimensionId, boolean visible) {
        ensureCurrentWorldContext();
        if (!activeApolloWorld || name == null || serverKey == null || worldKey == null) return;
        for (StaffWaypoint point : apolloPoints)
            if (serverKey.equals(point.getServerKey()) && worldKey.equals(point.getWorldKey())
                    && dimensionId == point.getDimensionId()
                    && activeApolloWorldName.equals(point.getApolloWorldName())
                    && name.equalsIgnoreCase(point.getLabel())) point.setVisible(visible);
    }

    /** Clears only the currently active Apollo world when the server sends ResetWaypointsMessage. */
    public synchronized void resetCurrentApolloWaypoints() {
        ensureCurrentWorldContext();
        Minecraft mc = Minecraft.getMinecraft();
        if (activeApolloWorld && mc != null && mc.thePlayer != null) {
            String server = ServerWaypointIntegration.currentServerKey(mc);
            String world = ServerWaypointIntegration.currentWorldKey(mc);
            int dimension = mc.thePlayer.dimension;
            for (int i = apolloPoints.size() - 1; i >= 0; i--) {
                StaffWaypoint point = apolloPoints.get(i);
                if (server.equals(point.getServerKey()) && world.equals(point.getWorldKey())
                        && dimension == point.getDimensionId()
                        && activeApolloWorldName.equals(point.getApolloWorldName())) apolloPoints.remove(i);
            }
        }
        activeApolloWorld = false;
        activeApolloWorldName = "";
    }

    /** Clears all session-only Apollo waypoints when a new server session starts. */
    public synchronized void resetApolloWaypoints() {
        apolloPoints.clear();
        activeApolloWorld = false;
        activeApolloWorldName = "";
    }

    /** Called when Minecraft unloads the current world; keep stored points for later world visits. */
    public synchronized void deactivateApolloWorld() {
        activeApolloWorld = false;
        activeApolloWorldName = "";
    }

    private void appendCurrentApolloPoints(List<StaffWaypoint> result, Minecraft mc) {
        if (mc == null || mc.thePlayer == null || !activeApolloWorld) return;
        String server = ServerWaypointIntegration.currentServerKey(mc);
        for (StaffWaypoint point : apolloPoints) {
            if (server.equals(point.getServerKey())
                    && ServerWaypointIntegration.belongsToCurrentWorld(point, mc)
                    && point.getDimensionId() == mc.thePlayer.dimension
                    && activeApolloWorldName.equals(point.getApolloWorldName())) result.add(point);
        }
    }

    public synchronized List<StaffWaypoint> getForCurrentWorld() {
        load();
        ensureCurrentWorldContext();
        Minecraft mc = Minecraft.getMinecraft();
        List<StaffWaypoint> result = new ArrayList<StaffWaypoint>();
        if (mc == null || mc.thePlayer == null) return Collections.unmodifiableList(result);
        String server = ServerWaypointIntegration.currentServerKey(mc);
        String profile = currentProfile();
        for (StaffWaypoint point : points) {
            if (ServerWaypointIntegration.belongsToCurrentWorld(point, mc) && server.equals(point.getServerKey())
                    && profile.equalsIgnoreCase(point.getProfileId()) && point.getDimensionId() == mc.thePlayer.dimension) result.add(point);
        }
        appendCurrentApolloPoints(result, mc);
        return Collections.unmodifiableList(result);
    }

    public synchronized StaffWaypoint find(String key) {
        ensureCurrentWorldContext();
        if (key == null) return null;
        load();
        String normalized = key.trim();
        if (normalized.isEmpty()) return null;
        Minecraft currentMinecraft = Minecraft.getMinecraft();
        String currentServer = ServerWaypointIntegration.currentServerKey(currentMinecraft);
        for (StaffWaypoint point : apolloPoints) {
            if (activeApolloWorld && currentMinecraft != null && currentMinecraft.thePlayer != null
                    && currentServer.equals(point.getServerKey())
                    && point.getDimensionId() == currentMinecraft.thePlayer.dimension
                    && activeApolloWorldName.equals(point.getApolloWorldName())
                    && ServerWaypointIntegration.belongsToCurrentWorld(point, currentMinecraft)
                    && (point.getId().equalsIgnoreCase(normalized)
                    || point.getLabel().equalsIgnoreCase(normalized))) return point;
        }
        String server = ServerWaypointIntegration.currentServerKey(Minecraft.getMinecraft());
        for (StaffWaypoint point : points) {
            if (!server.equals(point.getServerKey()) || !currentProfile().equalsIgnoreCase(point.getProfileId())
                    || !ServerWaypointIntegration.belongsToCurrentWorld(point, Minecraft.getMinecraft())) continue;
            if (point.getId().equalsIgnoreCase(normalized)
                    || point.getLabel().equalsIgnoreCase(normalized)) return point;
        }
        for (StaffWaypoint point : points) {
            if (server.equals(point.getServerKey()) && currentProfile().equalsIgnoreCase(point.getProfileId())
                    && ServerWaypointIntegration.belongsToCurrentWorld(point, Minecraft.getMinecraft())
                    && point.getId().regionMatches(true, 0, normalized, 0, normalized.length())) return point;
        }
        return null;
    }

    public synchronized boolean remove(String key) {
        StaffWaypoint point = find(key);
        if (point == null) return false;
        if (point.isApolloManaged()) {
            if (point.isRemovalPrevented()) return false;
            apolloPoints.remove(point);
            if (point.getId().equals(selectedId)) selectedId = "";
            if (getRoute().contains(point.getId())) clearRoute();
            return true;
        }
        points.remove(point);
        if (point.getId().equals(selectedId)) selectedId = "";
        if (getRoute().contains(point.getId())) clearRoute();
        save();
        return true;
    }

    public synchronized void clearCurrentServer() {
        load();
        ensureCurrentWorldContext();
        String server = ServerWaypointIntegration.currentServerKey(Minecraft.getMinecraft());
        String profile = currentProfile();
        Minecraft mc=Minecraft.getMinecraft();
        for (int i=points.size()-1; i>=0; i--)
            if (server.equals(points.get(i).getServerKey()) && profile.equalsIgnoreCase(points.get(i).getProfileId())
                    && ServerWaypointIntegration.belongsToCurrentWorld(points.get(i),mc)) points.remove(i);
        selectedId = "";
        clearRoute();
        save();
    }

    public synchronized void select(String id) {
        selectedId = id == null ? "" : id;
    }

    public synchronized StaffWaypoint getSelected() {
        return selectedId.isEmpty() ? null : find(selectedId);
    }

    public synchronized String getSelectedId() { return selectedId; }
    public synchronized RouteBetweenWaypoints getRoute() { return route; }
    public synchronized void setRoute(String startId, String endId) {
        if (route.set(startId, endId)) select(endId);
    }
    public synchronized boolean setRoute(List<StaffWaypoint> waypoints) {
        boolean set=route.setPath(waypoints);
        if(set)select(route.getEndWaypointId());
        return set;
    }
    public synchronized List<StaffWaypoint> getRouteWaypoints() {
        List<StaffWaypoint> result=new ArrayList<StaffWaypoint>();
        for(String id:route.getWaypointIds()) {
            StaffWaypoint point=find(id);
            if(point==null)return Collections.emptyList();
            result.add(point);
        }
        return Collections.unmodifiableList(result);
    }
    public synchronized void clearRoute() { route.clear(); }
    public synchronized void setActiveProfile(String profile) {
        if (profile == null || profile.trim().isEmpty()) throw new IllegalArgumentException("Profile name cannot be empty.");
        String normalized=profile.trim();
        if(normalized.length()>32)throw new IllegalArgumentException("Profile names can contain at most 32 characters.");
        WaypointSettings.setString("activeProfile",normalized);
        selectedId="";
        route.clear();
    }
    /**
     * Updates the waypoint owned by an AlphaHome without depending on the active waypoint profile
     * or the player's current dimension. Both stored identity keys must match the home record.
     */
    public synchronized boolean updateHomeWaypoint(String id, String expectedServerKey, String expectedWorldKey,
                                                    String label, double x, double y, double z, int dimension,
                                                    String newServerKey, String newWorldKey) {
        if (id == null || id.trim().isEmpty() || !finite(x) || !finite(y) || !finite(z)) return false;
        load();
        for (StaffWaypoint point : points) {
            if (id.equals(point.getId())
                    && expectedServerKey != null && expectedServerKey.equals(point.getServerKey())
                    && expectedWorldKey != null && expectedWorldKey.equals(point.getWorldKey())) {
                point.set(label, String.valueOf(dimension), x, y, z);
                point.setContext(newServerKey, dimension);
                point.setWorldKey(newWorldKey);
                point.setCategory("Homes");
                point.setColor(0xFFC83D);
                save();
                return true;
            }
        }
        return false;
    }

    /** Renames only the waypoint linked to a home, after validating its world identity. */
    public synchronized boolean renameHomeWaypoint(String id, String expectedServerKey,
                                                   String expectedWorldKey, String newLabel) {
        if (id == null || id.trim().isEmpty() || newLabel == null || newLabel.trim().isEmpty()) return false;
        load();
        for (StaffWaypoint point : points) {
            if (id.equals(point.getId())
                    && expectedServerKey != null && expectedServerKey.equals(point.getServerKey())
                    && expectedWorldKey != null && expectedWorldKey.equals(point.getWorldKey())) {
                point.setLabel(newLabel.trim());
                save();
                return true;
            }
        }
        return false;
    }

    /** Removes only the exact waypoint linked to a home record. */
    public synchronized boolean removeHomeWaypoint(String id, String expectedServerKey, String expectedWorldKey) {
        if (id == null || id.trim().isEmpty()) return false;
        load();
        for (int index = 0; index < points.size(); index++) {
            StaffWaypoint point = points.get(index);
            if (id.equals(point.getId())
                    && expectedServerKey != null && expectedServerKey.equals(point.getServerKey())
                    && expectedWorldKey != null && expectedWorldKey.equals(point.getWorldKey())) {
                points.remove(index);
                if (id.equals(selectedId)) selectedId = "";
                if (route.contains(id)) clearRoute();
                save();
                return true;
            }
        }
        return false;
    }

    /** Removes one exact death waypoint from the central store, regardless of server/profile/world. */
    public synchronized boolean removeDeathWaypointById(String id) {
        if (id == null || id.trim().isEmpty()) return false;
        load();
        for (int index = 0; index < points.size(); index++) {
            StaffWaypoint point = points.get(index);
            if (id.equals(point.getId()) && point.isDeathWaypoint()) {
                points.remove(index);
                if (id.equals(selectedId)) selectedId = "";
                if (route.contains(id)) clearRoute();
                save();
                return true;
            }
        }
        return false;
    }

    public synchronized void saveChanges() { save(); }

    public synchronized List<StaffWaypoint> getSortedCurrentWorld() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc == null || mc.thePlayer == null) return getForCurrentWorld();
        return new WaypointsSortedByDistance().sort(getForCurrentWorld(),
                ServerWaypointIntegration.currentServerKey(mc), currentProfile(), mc.thePlayer.dimension,
                mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ,
                WaypointSettings.getString("sortMode","distance"));
    }

    public synchronized int addAllImported(List<StaffWaypoint> imported) {
        if (imported == null || imported.isEmpty()) return 0;
        load();
        int added = 0;
        for (StaffWaypoint point : imported) if (copyImported(point)) added++;
        if (added > 0) save();
        return added;
    }

    public File getExportFile() {
        File base = new File(Minecraft.getMinecraft().mcDataDir, "config/alphaclient");
        if (!base.exists()) base.mkdirs();
        return new File(base, "waypoints-share.tsv");
    }
}
