package com.alpharip.staffmod.Cosmetics.System;

import java.util.Locale;

/**
 * Shared, renderer-independent references to one cosmetic's 3D model and texture.
 *
 * Resource identifiers are stored as strings so the catalog metadata does not
 * depend on a particular renderer or client runtime.
 */
public final class CosmeticModelDefinition {
    private final String modelResource;
    private final String textureResource;

    public CosmeticModelDefinition(String modelResource, String textureResource) {
        this.modelResource = normalizeResource(modelResource, "model");
        this.textureResource = normalizeResource(textureResource, "texture");
    }

    public String getModelResource() {
        return modelResource;
    }

    public String getTextureResource() {
        return textureResource;
    }

    private static String normalizeResource(String value, String kind) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Cosmetic " + kind + " resource cannot be empty.");
        }

        String resource = value.trim().toLowerCase(Locale.ROOT);
        int separator = resource.indexOf(':');
        if (separator <= 0 || separator != resource.lastIndexOf(':') || separator == resource.length() - 1) {
            throw new IllegalArgumentException("Cosmetic " + kind + " resource must use namespace:path format.");
        }

        String namespace = resource.substring(0, separator);
        String path = resource.substring(separator + 1);
        if (!namespace.matches("[a-z0-9_.-]+")
                || !path.matches("[a-z0-9/._-]+")
                || path.startsWith("/")
                || path.contains("../")
                || path.equals("..")
                || path.endsWith("/..")) {
            throw new IllegalArgumentException("Invalid cosmetic " + kind + " resource: " + value);
        }

        return resource;
    }
}
