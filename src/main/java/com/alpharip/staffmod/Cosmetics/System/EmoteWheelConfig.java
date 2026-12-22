package com.alpharip.staffmod.Cosmetics.System;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.Set;

/** Stores the locally selected emotes shown in the radial wheel. */
public final class EmoteWheelConfig {
    private static final String FILE_NAME = "alphastaffmod_emote_wheel.properties";
    private static final String PROPERTY_KEY = "selectedEmotes";
    private static final Set<String> selectedEmotes = new LinkedHashSet<String>();
    private static boolean loaded;

    private EmoteWheelConfig() { }

    private static File getFile() {
        File configDirectory = new File(new File(System.getProperty("user.dir")), "config");
        if (!configDirectory.exists()) configDirectory.mkdirs();
        return new File(configDirectory, FILE_NAME);
    }

    private static synchronized void load() {
        if (loaded) return;
        loaded = true;
        File file = getFile();
        if (!file.isFile()) {
            // Preserve the existing first-run behaviour: Wave is initially on the wheel.
            selectedEmotes.add("wave");
            selectedEmotes.add("fly");
            save();
            return;
        }

        Properties properties = new Properties();
        FileInputStream input = null;
        try {
            input = new FileInputStream(file);
            properties.load(input);
            String stored = properties.getProperty(PROPERTY_KEY, "");
            for (String id : stored.split(",")) {
                if (id != null && !id.trim().isEmpty()) {
                    selectedEmotes.add(normalize(id));
                }
            }
        } catch (Exception exception) {
            System.err.println("[AlphaClient] Could not load emote wheel configuration: "
                    + exception.getMessage());
        } finally {
            if (input != null) {
                try { input.close(); } catch (Exception ignored) { }
            }
        }
    }

    public static synchronized Set<String> getSelectedEmoteIds() {
        load();
        return Collections.unmodifiableSet(new LinkedHashSet<String>(selectedEmotes));
    }

    public static synchronized boolean contains(String emoteId) {
        load();
        return emoteId != null && selectedEmotes.contains(normalize(emoteId));
    }

    public static synchronized boolean add(String emoteId) {
        if (emoteId == null || emoteId.trim().isEmpty()) return false;
        load();
        boolean changed = selectedEmotes.add(normalize(emoteId));
        if (changed) save();
        return changed;
    }

    public static synchronized boolean remove(String emoteId) {
        if (emoteId == null) return false;
        load();
        boolean changed = selectedEmotes.remove(normalize(emoteId));
        if (changed) save();
        return changed;
    }

    private static void save() {
        Properties properties = new Properties();
        StringBuilder ids = new StringBuilder();
        for (String id : selectedEmotes) {
            if (ids.length() > 0) ids.append(',');
            ids.append(id);
        }
        properties.setProperty(PROPERTY_KEY, ids.toString());

        FileOutputStream output = null;
        try {
            output = new FileOutputStream(getFile());
            properties.store(output, "AlphaClient Emote Wheel");
        } catch (Exception exception) {
            System.err.println("[AlphaClient] Could not save emote wheel configuration: "
                    + exception.getMessage());
        } finally {
            if (output != null) {
                try { output.close(); } catch (Exception ignored) { }
            }
        }
    }

    private static String normalize(String id) {
        return id.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
