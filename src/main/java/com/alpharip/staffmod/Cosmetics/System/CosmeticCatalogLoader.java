package com.alpharip.staffmod.Cosmetics.System;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * Reads the cosmetic catalog bundled in Minecraft resources.
 *
 * The catalog contains metadata only. OBJ meshes and PNG textures remain
 * separate resource files and are loaded on demand by CosmeticObjModelLoader.
 */
public final class CosmeticCatalogLoader {
    private CosmeticCatalogLoader() {
    }

    /**
     * Loads a complete catalog from one JSON resource.
     *
     * Expected format:
     * {
     *   "cosmetics": [
     *     {
     *       "id": "example_hat",
     *       "name": "Example Hat",
     *       "type": "HAT",
     *       "description": "Optional description",
     *       "model": "alphastaffmod:cosmetics/models/example_hat.obj",
     *       "texture": "alphastaffmod:cosmetics/textures/example_hat.png"
     *     }
     *   ]
     * }
     *
     * Every catalog entry must reference a 3D OBJ model and a PNG texture.
     */
    public static CosmeticRegistry load(ResourceLocation catalogResource,
                                        IResourceManager resourceManager) throws IOException {
        if (catalogResource == null) {
            throw new IllegalArgumentException("Cosmetic catalog resource cannot be null.");
        }
        if (resourceManager == null) {
            throw new IllegalArgumentException("Minecraft resource manager cannot be null.");
        }

        IResource resource = resourceManager.getResource(catalogResource);
        try (InputStream input = resource.getInputStream();
             InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
            JsonElement rootElement;
            try {
                rootElement = new JsonParser().parse(reader);
            } catch (RuntimeException exception) {
                throw new IOException("Invalid cosmetic catalog JSON: " + catalogResource, exception);
            }

            if (rootElement == null || !rootElement.isJsonObject()) {
                throw new IOException("Cosmetic catalog must contain a JSON object: " + catalogResource);
            }

            JsonObject root = rootElement.getAsJsonObject();
            JsonElement cosmeticsElement = root.get("cosmetics");
            if (cosmeticsElement == null || !cosmeticsElement.isJsonArray()) {
                throw new IOException("Cosmetic catalog must contain a 'cosmetics' array: " + catalogResource);
            }

            CosmeticRegistry registry = new CosmeticRegistry();
            JsonArray cosmetics = cosmeticsElement.getAsJsonArray();
            for (int index = 0; index < cosmetics.size(); index++) {
                JsonElement element = cosmetics.get(index);
                if (element == null || !element.isJsonObject()) {
                    throw entryError(catalogResource, index, "entry must be a JSON object");
                }

                JsonObject item = element.getAsJsonObject();
                String id = requiredString(item, "id", catalogResource, index);
                String name = requiredString(item, "name", catalogResource, index);
                String typeName = requiredString(item, "type", catalogResource, index);
                String model = requiredString(item, "model", catalogResource, index);
                String texture = requiredString(item, "texture", catalogResource, index);
                String description = optionalString(item, "description", catalogResource, index);

                CosmeticType type;
                try {
                    type = CosmeticType.valueOf(typeName.trim().toUpperCase(Locale.ROOT));
                } catch (IllegalArgumentException exception) {
                    throw entryError(catalogResource, index, "unsupported cosmetic type '" + typeName + "'");
                }

                if (!model.toLowerCase(Locale.ROOT).endsWith(".obj")) {
                    throw entryError(catalogResource, index, "'model' must reference a .obj file");
                }
                if (!texture.toLowerCase(Locale.ROOT).endsWith(".png")) {
                    throw entryError(catalogResource, index, "'texture' must reference a .png file");
                }

                try {
                    CosmeticModelDefinition modelDefinition = new CosmeticModelDefinition(model, texture);
                    registry.register(new CosmeticDefinition(id, name, type, description, modelDefinition));
                } catch (IllegalArgumentException exception) {
                    throw entryError(catalogResource, index, exception.getMessage());
                }
            }

            return registry;
        }
    }

    private static String requiredString(JsonObject item, String key,
                                         ResourceLocation resource, int index) throws IOException {
        JsonElement element = item.get(key);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()
                || !element.getAsJsonPrimitive().isString()) {
            throw entryError(resource, index, "'" + key + "' must be a non-empty string");
        }
        String value = element.getAsString().trim();
        if (value.isEmpty()) throw entryError(resource, index, "'" + key + "' must be a non-empty string");
        return value;
    }

    private static String optionalString(JsonObject item, String key,
                                         ResourceLocation resource, int index) throws IOException {
        JsonElement element = item.get(key);
        if (element == null || element.isJsonNull()) return "";
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
            throw entryError(resource, index, "'" + key + "' must be a string when provided");
        }
        return element.getAsString().trim();
    }

    private static IOException entryError(ResourceLocation resource, int index, String message) {
        return new IOException("Invalid cosmetic catalog " + resource + " entry " + index + ": " + message);
    }
}
