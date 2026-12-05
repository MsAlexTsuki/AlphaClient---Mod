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
import java.util.ArrayList;
import java.util.List;

/**
 * Parses cosmetic metadata from the external catalog cache.
 *
 * OBJ meshes and PNG textures are separate account-owned assets and are
 * loaded on demand from the active account's local cache.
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
     *       "texture": "alphastaffmod:cosmetics/textures/example_hat.png",
       "animation": {
         "frameDurationMs": 100,
         "frames": [
           "alphastaffmod:cosmetics/textures/example_hat_00.png",
           "alphastaffmod:cosmetics/textures/example_hat_01.png"
         ]
       }
     *     }
     *   ]
     * }
     *
     * A 3D OBJ model and PNG texture are optional for metadata-only cosmetics,
     * but must be provided together. Animated cosmetics require a 3D model.
     * Optional animations provide a list of PNG frames and a frame duration.
     */
    public static CosmeticRegistry load(ResourceLocation catalogResource,
                                        IResourceManager resourceManager) throws IOException {
        if (catalogResource == null) throw new IllegalArgumentException("Cosmetic catalog resource cannot be null.");
        if (resourceManager == null) throw new IllegalArgumentException("Minecraft resource manager cannot be null.");
        IResource resource = resourceManager.getResource(catalogResource);
        try (InputStream input = resource.getInputStream()) {
            return load(input, catalogResource.toString());
        }
    }

    /** Loads the same catalog format from the external on-disk cosmetics cache. */
    public static CosmeticRegistry load(java.io.File catalogFile) throws IOException {
        if (catalogFile == null || !catalogFile.isFile()) {
            throw new IOException("External cosmetic catalog does not exist: " + catalogFile);
        }
        try (InputStream input = new java.io.FileInputStream(catalogFile)) {
            return load(input, catalogFile.getAbsolutePath());
        }
    }

    private static CosmeticRegistry load(InputStream input, String sourceName) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
            JsonElement rootElement;
            try {
                rootElement = new JsonParser().parse(reader);
            } catch (RuntimeException exception) {
                throw new IOException("Invalid cosmetic catalog JSON: " + sourceName, exception);
            }

            if (rootElement == null || !rootElement.isJsonObject()) {
                throw new IOException("Cosmetic catalog must contain a JSON object: " + sourceName);
            }

            JsonObject root = rootElement.getAsJsonObject();
            JsonElement cosmeticsElement = root.get("cosmetics");
            if (cosmeticsElement == null || !cosmeticsElement.isJsonArray()) {
                throw new IOException("Cosmetic catalog must contain a 'cosmetics' array: " + sourceName);
            }

            CosmeticRegistry registry = new CosmeticRegistry();
            JsonArray cosmetics = cosmeticsElement.getAsJsonArray();
            for (int index = 0; index < cosmetics.size(); index++) {
                JsonElement element = cosmetics.get(index);
                if (element == null || !element.isJsonObject()) {
                    throw entryError(sourceName, index, "entry must be a JSON object");
                }

                JsonObject item = element.getAsJsonObject();
                String id = requiredString(item, "id", sourceName, index);
                String name = requiredString(item, "name", sourceName, index);
                String typeName = requiredString(item, "type", sourceName, index);
                String model = optionalString(item, "model", sourceName, index);
                String texture = optionalString(item, "texture", sourceName, index);
                String description = optionalString(item, "description", sourceName, index);
                List<CosmeticType> additionalCategories = optionalCategories(item, sourceName, index);
                CosmeticAnimationDefinition animation = optionalAnimation(item, sourceName, index);

                CosmeticType type;
                try {
                    type = CosmeticType.valueOf(typeName.trim().toUpperCase(Locale.ROOT));
                } catch (IllegalArgumentException exception) {
                    throw entryError(sourceName, index, "unsupported cosmetic type '" + typeName + "'");
                }

                boolean hasModel = !model.isEmpty();
                boolean hasTexture = !texture.isEmpty();
                if (hasModel != hasTexture) {
                    throw entryError(sourceName, index, "'model' and 'texture' must either both be provided or both be omitted");
                }
                if (animation != null && !hasModel) {
                    throw entryError(sourceName, index, "animated cosmetics must provide a 3D model and texture");
                }

                CosmeticModelDefinition modelDefinition = null;
                if (hasModel) {
                    if (!model.toLowerCase(Locale.ROOT).endsWith(".obj")) {
                        throw entryError(sourceName, index, "'model' must reference a .obj file");
                    }
                    if (!texture.toLowerCase(Locale.ROOT).endsWith(".png")) {
                        throw entryError(sourceName, index, "'texture' must reference a .png file");
                    }
                    modelDefinition = new CosmeticModelDefinition(model, texture);
                }

                try {
                    registry.register(new CosmeticDefinition(id, name, type, description, modelDefinition,
                            animation, additionalCategories));
                } catch (IllegalArgumentException exception) {
                    throw entryError(sourceName, index, exception.getMessage());
                }
            }

            return registry;
    }

    }

    private static List<CosmeticType> optionalCategories(JsonObject item,
                                                         String resource,
                                                         int index) throws IOException {
        JsonElement categoriesElement = item.get("additionalCategories");
        List<CosmeticType> categories = new ArrayList<CosmeticType>();
        if (categoriesElement == null || categoriesElement.isJsonNull()) return categories;
        if (!categoriesElement.isJsonArray()) {
            throw entryError(resource, index, "'additionalCategories' must be an array");
        }

        JsonArray categoryArray = categoriesElement.getAsJsonArray();
        for (int categoryIndex = 0; categoryIndex < categoryArray.size(); categoryIndex++) {
            JsonElement categoryElement = categoryArray.get(categoryIndex);
            if (categoryElement == null || !categoryElement.isJsonPrimitive()
                    || !categoryElement.getAsJsonPrimitive().isString()) {
                throw entryError(resource, index, "'additionalCategories' entries must be strings");
            }
            String categoryName = categoryElement.getAsString().trim();
            if (categoryName.isEmpty()) {
                throw entryError(resource, index, "'additionalCategories' entries cannot be empty");
            }
            try {
                categories.add(CosmeticType.valueOf(categoryName.toUpperCase(Locale.ROOT)));
            } catch (IllegalArgumentException exception) {
                throw entryError(resource, index, "unsupported additional cosmetic category '" + categoryName + "'");
            }
        }
        return categories;
    }

    private static CosmeticAnimationDefinition optionalAnimation(JsonObject item,
                                                                      String resource,
                                                                      int index) throws IOException {
        JsonElement animationElement = item.get("animation");
        if (animationElement == null || animationElement.isJsonNull()) return null;
        if (!animationElement.isJsonObject()) throw entryError(resource, index, "'animation' must be an object");

        JsonObject animation = animationElement.getAsJsonObject();
        JsonElement durationElement = animation.get("frameDurationMs");
        if (durationElement == null || !durationElement.isJsonPrimitive()
                || !durationElement.getAsJsonPrimitive().isNumber()) {
            throw entryError(resource, index, "'animation.frameDurationMs' must be a number");
        }
        int frameDurationMs;
        try {
            frameDurationMs = durationElement.getAsInt();
        } catch (RuntimeException exception) {
            throw entryError(resource, index, "'animation.frameDurationMs' must be a whole number");
        }

        JsonElement framesElement = animation.get("frames");
        if (framesElement == null || !framesElement.isJsonArray()) {
            throw entryError(resource, index, "'animation.frames' must be an array");
        }
        List<String> frames = new ArrayList<String>();
        JsonArray frameArray = framesElement.getAsJsonArray();
        for (int frameIndex = 0; frameIndex < frameArray.size(); frameIndex++) {
            JsonElement frameElement = frameArray.get(frameIndex);
            if (frameElement == null || !frameElement.isJsonPrimitive()
                    || !frameElement.getAsJsonPrimitive().isString()) {
                throw entryError(resource, index, "'animation.frames' entries must be strings");
            }
            String frame = frameElement.getAsString().trim();
            if (frame.isEmpty() || !frame.toLowerCase(Locale.ROOT).endsWith(".png")) {
                throw entryError(resource, index, "animation frames must reference .png files");
            }
            frames.add(frame);
        }
        try {
            return new CosmeticAnimationDefinition(frames, frameDurationMs);
        } catch (IllegalArgumentException exception) {
            throw entryError(resource, index, exception.getMessage());
        }
    }

    private static int requiredAnimationInt(JsonObject animation, String key,
                                            String resource, int index) throws IOException {
        JsonElement element = animation.get(key);
        if (element == null || !element.isJsonPrimitive()
                || !element.getAsJsonPrimitive().isNumber()) {
            throw entryError(resource, index, "'animation." + key + "' must be a number");
        }
        try {
            return element.getAsInt();
        } catch (RuntimeException exception) {
            throw entryError(resource, index, "'animation." + key + "' must be a whole number");
        }
    }

    private static String requiredString(JsonObject item, String key,
                                         String resource, int index) throws IOException {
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
                                         String resource, int index) throws IOException {
        JsonElement element = item.get(key);
        if (element == null || element.isJsonNull()) return "";
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
            throw entryError(resource, index, "'" + key + "' must be a string when provided");
        }
        return element.getAsString().trim();
    }

    private static IOException entryError(String resource, int index, String message) {
        return new IOException("Invalid cosmetic catalog " + resource + " entry " + index + ": " + message);
    }
}
