package com.alpharip.staffmod.Cosmetics.System;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Immutable frame sequence for a time-based cosmetic texture animation. */
public final class CosmeticAnimationDefinition {
    private final List<String> frameTextures;
    private final int frameDurationMs;
    private final String atlasResource;
    private final int columns;
    private final int rows;
    private final int frameCount;

    /** Backwards-compatible animation definition using individual PNG frames. */
    public CosmeticAnimationDefinition(List<String> frameTextures, int frameDurationMs) {
        if (frameTextures == null || frameTextures.size() < 2) {
            throw new IllegalArgumentException("A cosmetic animation requires at least two PNG frames.");
        }
        validateFrameDuration(frameDurationMs);
        List<String> normalizedFrames = new ArrayList<String>(frameTextures.size());
        for (String frame : frameTextures) normalizedFrames.add(normalizePngResource(frame, "animation frame"));
        this.frameTextures = Collections.unmodifiableList(normalizedFrames);
        this.frameDurationMs = frameDurationMs;
        this.atlasResource = null;
        this.columns = 0;
        this.rows = 0;
        this.frameCount = normalizedFrames.size();
    }

    /** Animation definition backed by one generated sprite atlas. */
    public CosmeticAnimationDefinition(String atlasResource, int columns, int rows,
                                       int frameCount, int frameDurationMs) {
        validateFrameDuration(frameDurationMs);
        if (columns < 1 || rows < 1 || frameCount < 2 || frameCount > columns * rows) {
            throw new IllegalArgumentException("Invalid cosmetic animation atlas dimensions or frame count.");
        }
        this.frameTextures = Collections.emptyList();
        this.frameDurationMs = frameDurationMs;
        this.atlasResource = normalizePngResource(atlasResource, "animation atlas");
        this.columns = columns;
        this.rows = rows;
        this.frameCount = frameCount;
    }

    public List<String> getFrameTextures() { return frameTextures; }
    public int getFrameDurationMs() { return frameDurationMs; }
    public boolean isAtlasAnimation() { return atlasResource != null; }
    public String getAtlasResource() { return atlasResource; }
    public int getColumns() { return columns; }
    public int getRows() { return rows; }
    public int getFrameCount() { return frameCount; }

    /** Returns the current looping frame index using the supplied clock time. */
    public int getFrameIndex(long currentTimeMillis) {
        long frameNumber = Math.max(0L, currentTimeMillis) / frameDurationMs;
        return (int) (frameNumber % frameCount);
    }

    /** Returns the current frame resource for legacy animations, or the atlas resource. */
    public String getFrameTextureResource(long currentTimeMillis) {
        if (isAtlasAnimation()) return atlasResource;
        return frameTextures.get(getFrameIndex(currentTimeMillis));
    }

    private static void validateFrameDuration(int frameDurationMs) {
        if (frameDurationMs < 1 || frameDurationMs > 60000) {
            throw new IllegalArgumentException("Cosmetic animation frame duration must be between 1 and 60000 ms.");
        }
    }

    private static String normalizePngResource(String value, String kind) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Cosmetic " + kind + " resource cannot be empty.");
        }
        String resource = value.trim().toLowerCase(Locale.ROOT);
        int separator = resource.indexOf(':');
        if (separator <= 0 || separator != resource.lastIndexOf(':')
                || separator == resource.length() - 1 || !resource.endsWith(".png")) {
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
