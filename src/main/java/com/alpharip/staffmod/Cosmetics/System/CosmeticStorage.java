package com.alpharip.staffmod.Cosmetics.System;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.EnumMap;
import java.util.Map;

/** Reads and writes the local cosmetic profile without requiring a network service. */
public final class CosmeticStorage {
    private CosmeticStorage() { }

    public static CosmeticPlayerData load(File file) {
        CosmeticPlayerData data = new CosmeticPlayerData();
        if (file == null || !file.isFile()) return data;

        FileReader reader = null;
        try {
            reader = new FileReader(file);
            JsonElement rootElement = new JsonParser().parse(reader);
            if (rootElement == null || !rootElement.isJsonObject()) return data;

            JsonObject root = rootElement.getAsJsonObject();
            JsonArray owned = root.getAsJsonArray("owned");
            java.util.List<String> ownedIds = new java.util.ArrayList<String>();
            if (owned != null) {
                for (JsonElement element : owned) {
                    if (element != null && element.isJsonPrimitive()) ownedIds.add(element.getAsString());
                }
            }
            data.restoreOwned(ownedIds);

            JsonObject equippedObject = root.getAsJsonObject("equipped");
            Map<CosmeticType, String> equipped = new EnumMap<CosmeticType, String>(CosmeticType.class);
            if (equippedObject != null) {
                for (CosmeticType type : CosmeticType.values()) {
                    JsonElement value = equippedObject.get(type.name());
                    if (value != null && value.isJsonPrimitive()) {
                        String id = value.getAsString();
                        if (!id.trim().isEmpty()) equipped.put(type, id.trim().toLowerCase(java.util.Locale.ROOT));
                    }
                }
            }
            data.restoreEquipped(equipped);
        } catch (Exception exception) {
            java.lang.System.err.println("[AlphaClient] Could not load cosmetic profile: " + exception.getMessage());
        } finally {
            if (reader != null) try { reader.close(); } catch (IOException ignored) { }
        }
        return data;
    }

    public static void save(File file, CosmeticPlayerData data) throws IOException {
        if (file == null) throw new IllegalArgumentException("Cosmetic profile file cannot be null.");
        if (data == null) throw new IllegalArgumentException("Cosmetic player data cannot be null.");

        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new IOException("Could not create cosmetic config directory: " + parent.getAbsolutePath());
        }

        JsonObject root = new JsonObject();
        root.addProperty("schemaVersion", 1);
        JsonArray owned = new JsonArray();
        for (String id : data.getOwnedCosmeticIds()) owned.add(new JsonPrimitive(id));
        root.add("owned", owned);

        JsonObject equipped = new JsonObject();
        for (Map.Entry<CosmeticType, String> entry : data.getEquippedByType().entrySet()) {
            equipped.addProperty(entry.getKey().name(), entry.getValue());
        }
        root.add("equipped", equipped);

        File temporary = new File(file.getParentFile(), file.getName() + ".tmp");
        FileWriter writer = null;
        try {
            writer = new FileWriter(temporary);
            writer.write(root.toString());
            writer.flush();
        } finally {
            if (writer != null) writer.close();
        }

        try {
            Files.move(temporary.toPath(), file.toPath(),
                    StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException atomicFailure) {
            try {
                Files.move(temporary.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException fallbackFailure) {
                fallbackFailure.addSuppressed(atomicFailure);
                throw fallbackFailure;
            }
        }
    }
}
