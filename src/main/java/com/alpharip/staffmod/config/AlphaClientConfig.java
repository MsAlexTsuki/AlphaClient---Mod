// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.config;

import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.FMLClientHandler;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/** Persists module enable states to config/alphaclient.json. */
public final class AlphaClientConfig {
    private static boolean loading = false;
    private static boolean apolloNametagsEnabled = true;
    private static boolean apolloNametagPlayerNameEnabled = true;
    private static boolean apolloNametagFactionDtrEnabled = true;
    private static boolean apolloNametagHpEnabled = true;
    private static boolean apolloNametagCpsEnabled = true;
    private static boolean apolloNametagMsEnabled = true;

    private AlphaClientConfig() {
    }

    public static synchronized void load() {
        File file = getConfigFile();
        if (!file.isFile()) {
            save();
            return;
        }
        loading = true;
        FileReader reader = null;
        try {
            reader = new FileReader(file);
            JsonElement root = new JsonParser().parse(reader);
            if (root != null && root.isJsonObject()) {
                JsonObject rootObject = root.getAsJsonObject();
                JsonElement apolloNametags = rootObject.get("apolloNametagsEnabled");
                if (apolloNametags != null && apolloNametags.isJsonPrimitive()) {
                    try {
                        apolloNametagsEnabled = apolloNametags.getAsBoolean();
                    } catch (Exception ignored) {
                    }
                }
                apolloNametagPlayerNameEnabled = readBoolean(rootObject, "apolloNametagPlayerNameEnabled", true);
                apolloNametagFactionDtrEnabled = readBoolean(rootObject, "apolloNametagFactionDtrEnabled", true);
                apolloNametagHpEnabled = readBoolean(rootObject, "apolloNametagHpEnabled", true);
                apolloNametagCpsEnabled = readBoolean(rootObject, "apolloNametagCpsEnabled", true);
                apolloNametagMsEnabled = readBoolean(rootObject, "apolloNametagMsEnabled", true);
                JsonObject modules = rootObject.getAsJsonObject("modules");
                if (modules != null) {
                    for (AlphaModule module : AlphaModuleRegistry.getAll()) {
                        JsonElement value = modules.get(module.getId());
                        if (value != null && value.isJsonPrimitive()) {
                            try {
                                module.restoreEnabledState(value.getAsBoolean());
                            } catch (Exception ignored) {
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("[AlphaClient] Could not load module config: " + e.getMessage());
        } finally {
            if (reader != null) {
                try { reader.close(); } catch (Exception ignored) { }
            }
            loading = false;
        }
        save();
    }

    public static synchronized void saveModuleState(String moduleId, boolean enabled) {
        if (!loading) save();
    }

    public static synchronized boolean isApolloNametagsEnabled() {
        return apolloNametagsEnabled;
    }

    public static synchronized void setApolloNametagsEnabled(boolean enabled) {
        if (apolloNametagsEnabled != enabled) {
            apolloNametagsEnabled = enabled;
            save();
        }
    }

    public static synchronized boolean isApolloNametagLineEnabled(int lineIndex) {
        switch (lineIndex) {
            case 0: return apolloNametagPlayerNameEnabled;
            case 1: return apolloNametagFactionDtrEnabled;
            case 2: return apolloNametagHpEnabled;
            case 3: return apolloNametagCpsEnabled;
            case 4: return apolloNametagMsEnabled;
            default: return true;
        }
    }

    public static synchronized void setApolloNametagLineEnabled(int lineIndex, boolean enabled) {
        boolean changed = false;
        switch (lineIndex) {
            case 0:
                changed = apolloNametagPlayerNameEnabled != enabled;
                apolloNametagPlayerNameEnabled = enabled;
                break;
            case 1:
                changed = apolloNametagFactionDtrEnabled != enabled;
                apolloNametagFactionDtrEnabled = enabled;
                break;
            case 2:
                changed = apolloNametagHpEnabled != enabled;
                apolloNametagHpEnabled = enabled;
                break;
            case 3:
                changed = apolloNametagCpsEnabled != enabled;
                apolloNametagCpsEnabled = enabled;
                break;
            case 4:
                changed = apolloNametagMsEnabled != enabled;
                apolloNametagMsEnabled = enabled;
                break;
            default: return;
        }
        if (changed) save();
    }

    private static boolean readBoolean(JsonObject object, String key, boolean fallback) {
        JsonElement value = object.get(key);
        if (value == null || !value.isJsonPrimitive()) return fallback;
        try { return value.getAsBoolean(); } catch (Exception ignored) { return fallback; }
    }

    public static synchronized void save() {
        File file = getConfigFile();
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            System.out.println("[AlphaClient] Could not create config directory.");
            return;
        }
        JsonObject root = new JsonObject();
        root.addProperty("apolloNametagsEnabled", apolloNametagsEnabled);
        root.addProperty("apolloNametagPlayerNameEnabled", apolloNametagPlayerNameEnabled);
        root.addProperty("apolloNametagFactionDtrEnabled", apolloNametagFactionDtrEnabled);
        root.addProperty("apolloNametagHpEnabled", apolloNametagHpEnabled);
        root.addProperty("apolloNametagCpsEnabled", apolloNametagCpsEnabled);
        root.addProperty("apolloNametagMsEnabled", apolloNametagMsEnabled);
        JsonObject modules = new JsonObject();
        for (AlphaModule module : AlphaModuleRegistry.getAll()) {
            modules.addProperty(module.getId(), module.isConfiguredEnabled());
        }
        root.add("modules", modules);
        FileWriter writer = null;
        try {
            writer = new FileWriter(file);
            writer.write(root.toString());
            writer.flush();
        } catch (Exception e) {
            System.out.println("[AlphaClient] Could not save module config: " + e.getMessage());
        } finally {
            if (writer != null) {
                try { writer.close(); } catch (Exception ignored) { }
            }
        }
    }

    private static File getConfigFile() {
        Minecraft mc = FMLClientHandler.instance().getClient();
        File base = mc == null ? new File(".") : mc.mcDataDir;
        return new File(new File(base, "config"), "alphaclient.json");
    }
}
