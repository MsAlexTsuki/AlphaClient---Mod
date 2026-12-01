package com.alpharip.staffmod.Cosmetics.System;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Immutable frame sequence for a time-based cosmetic texture animation. */
public final class CosmeticAnimationDefinition {
    private final List<String> frameTextures;
    private final int frameDurationMs;

    public CosmeticAnimationDefinition(List<String> frameTextures, int frameDurationMs) {
        if (frameTextures == null || frameTextures.size() < 2) {
            throw new IllegalArgumentException("A cosmetic animation requires at least two PNG frames.");
        }
        if (frameDurationMs < 1 || frameDurationMs > 60000) {
            throw new IllegalArgumentException("Cosmetic animation frame duration must be between 1 and 60000 ms.");
        }

        List<String> normalizedFrames = new ArrayList<String>(frameTextures.size());
        for (String frame : frameTextures) {
            if (frame == null || frame.trim().isEmpty()) {
                throw new IllegalArgumentException("Cosmetic animation frame resource cannot be empty.");
            }
            String resource = frame.trim().toLowerCase(Locale.ROOT);
            int separator = resource.indexOf(':');
            if (separator <= 0 || separator != resource.lastIndexOf(':')
                    || separator == resource.length() - 1
                    || !resource.toLowerCase(Locale.ROOT).endsWith(".png")) {
                throw new IllegalArgumentException("Invalid cosmetic animation frame resource: " + frame);
            }
            String namespace = resource.substring(0, separator);
            String path = resource.substring(separator + 1);
            if (!namespace.matches("[a-z0-9_.-]+")
                    || !path.matches("[a-z0-9/._-]+")
                    || path.startsWith("/")
                    || path.contains("../")
                    || path.equals("..")
                    || path.endsWith("/..")) {
                throw new IllegalArgumentException("Invalid cosmetic animation frame resource: " + frame);
            }
            normalizedFrames.add(resource);
        }

        this.frameTextures = Collections.unmodifiableList(normalizedFrames);
        this.frameDurationMs = frameDurationMs;
    }

    public List<String> getFrameTextures() {
        return frameTextures;
    }

    public int getFrameDurationMs() {
        return frameDurationMs;
    }

    /** Returns the current looping frame using the supplied clock time. */
    public String getFrameTextureResource(long currentTimeMillis) {
        long frameNumber = Math.max(0L, currentTimeMillis) / frameDurationMs;
        int frameIndex = (int) (frameNumber % frameTextures.size());
        return frameTextures.get(frameIndex);
    }
}
