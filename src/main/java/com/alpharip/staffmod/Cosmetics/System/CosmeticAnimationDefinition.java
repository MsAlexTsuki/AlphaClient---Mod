package com.alpharip.staffmod.Cosmetics.System;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Immutable frame sequence for a time-based cosmetic texture animation. */
public final class CosmeticAnimationDefinition {
    private final List<String> frameTextures;
    private final int frameDurationMs;

    /** Animation definition using individual PNG frames. */
    public CosmeticAnimationDefinition(List<String> frameTextures, int frameDurationMs) {
        if (frameTextures == null || frameTextures.size() < 2) throw new IllegalArgumentException("A cosmetic animation requires at least two PNG frames.");
        validateFrameDuration(frameDurationMs);
        List<String> normalizedFrames = new ArrayList<String>(frameTextures.size());
        for (String frame : frameTextures) normalizedFrames.add(normalizeResource(frame, "animation frame", ".png"));
        this.frameTextures = Collections.unmodifiableList(normalizedFrames);
        this.frameDurationMs = frameDurationMs;
    }

    /** Returns an immutable list of every animation frame resource. */
    public List<String> getFrameTextureResources() {
        return frameTextures;
    }

    /** Returns the current frame index, looping through the PNG sequence. */
    public int getFrameIndex(long currentTimeMillis) {
        long elapsedMillis = Math.max(0L, currentTimeMillis);
        return (int) ((elapsedMillis / frameDurationMs) % frameTextures.size());
    }

    /** Returns the resource location for the current PNG animation frame. */
    public String getFrameTextureResource(long currentTimeMillis) {
        return frameTextures.get(getFrameIndex(currentTimeMillis));
    }

    private static void validateFrameDuration(int frameDurationMs) {
        if (frameDurationMs < 1 || frameDurationMs > 60000) throw new IllegalArgumentException("Cosmetic animation frame duration must be between 1 and 60000 ms.");
    }

    private static String normalizeResource(String value, String kind, String extension) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Cosmetic " + kind + " resource cannot be empty.");
        String resource = value.trim().toLowerCase(Locale.ROOT);
        int separator = resource.indexOf(':');
        if (separator <= 0 || separator != resource.lastIndexOf(':') || separator == resource.length() - 1 || !resource.endsWith(extension)) {
            throw new IllegalArgumentException("Invalid cosmetic " + kind + " resource: " + value);
        }
        String namespace = resource.substring(0, separator);
        String path = resource.substring(separator + 1);
        if (!namespace.matches("[a-z0-9_.-]+") || !path.matches("[a-z0-9/._-]+")
                || path.startsWith("/") || path.contains("../") || path.equals("..") || path.endsWith("/..")) {
            throw new IllegalArgumentException("Invalid cosmetic " + kind + " resource: " + value);
        }
        return resource;
    }
}
