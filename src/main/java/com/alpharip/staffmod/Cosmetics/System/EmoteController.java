package com.alpharip.staffmod.Cosmetics.System;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

/**
 * Plays local, one-shot player emotes and restores the camera mode that was
 * active before playback. The wave keyframes are taken from the supplied
 * Blockbench wave_emote.animation.json (2.4 seconds, once, Catmull-Rom).
 */
public final class EmoteController {
    private static final long DURATION_MS = 2400L;
    private static final long[] KEYFRAME_TIMES = {
            0L, 350L, 600L, 850L, 1100L, 1350L, 1600L, 1850L, 2100L, 2400L
    };
    private static final float[] RIGHT_ARM_Z_DEGREES = {
            0F, -125F, -148F, -105F, -148F, -105F, -148F, -110F, -60F, 0F
    };

    private static volatile boolean playing;
    private static volatile long startedAt;
    private static volatile EntityPlayer previewPlayer;
    private static volatile String previewEmoteId;
    private static volatile long previewStartedAt;
    private static int originalCameraMode = -1;

    private EmoteController() { }

    public static synchronized boolean startWave() {
        return startEmote("wave");
    }

    /** Starts a registered emote supported by the local animation controller. */
    public static synchronized boolean startEmote(String emoteId) {
        if (emoteId == null || !"wave".equalsIgnoreCase(emoteId.trim())) return false;
        Minecraft minecraft = Minecraft.getMinecraft();
        if (playing || minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null) {
            return false;
        }

        originalCameraMode = minecraft.gameSettings.thirdPersonView;
        if (originalCameraMode == 0) {
            minecraft.gameSettings.thirdPersonView = 1;
        }
        startedAt = System.currentTimeMillis();
        playing = true;
        return true;
    }

    public static synchronized void tick(Minecraft minecraft) {
        if (!playing) return;
        if (minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null
                || System.currentTimeMillis() - startedAt >= DURATION_MS) {
            stopAndRestoreCamera(minecraft);
        }
    }

    public static synchronized void stopAndRestoreCamera(Minecraft minecraft) {
        if (!playing && originalCameraMode < 0) return;
        playing = false;
        if (minecraft != null && minecraft.gameSettings != null && originalCameraMode >= 0) {
            minecraft.gameSettings.thirdPersonView = originalCameraMode;
        }
        originalCameraMode = -1;
    }

    public static boolean isPlaying() {
        return playing && System.currentTimeMillis() - startedAt < DURATION_MS;
    }

    /** Starts or maintains a looping animation on the isolated Cosmetics preview player. */
    public static synchronized void beginPreview(EntityPlayer entity, String emoteId) {
        if (entity == null || emoteId == null || !"wave".equalsIgnoreCase(emoteId.trim())) {
            clearPreview();
            return;
        }
        if (previewPlayer != entity || !emoteId.equalsIgnoreCase(previewEmoteId)) {
            previewStartedAt = System.currentTimeMillis();
        }
        previewPlayer = entity;
        previewEmoteId = emoteId;
    }

    /** Clears the temporary Cosmetics preview animation without affecting live playback. */
    public static synchronized void clearPreview() {
        previewPlayer = null;
        previewEmoteId = null;
        previewStartedAt = 0L;
    }

    public static boolean isPlayingLocal(EntityPlayer entity) {
        if (entity == null) return false;
        if (entity == previewPlayer && "wave".equalsIgnoreCase(previewEmoteId)) return true;

        Minecraft minecraft = Minecraft.getMinecraft();
        return isPlaying() && minecraft != null && minecraft.thePlayer != null
                && minecraft.thePlayer.getUniqueID().equals(entity.getUniqueID());
    }

    /** Returns the right-arm Euler rotation in radians for the current live or preview frame. */
    public static float[] getRightArmRotation(EntityPlayer entity) {
        long now = System.currentTimeMillis();
        long elapsed;
        if (entity != null && entity == previewPlayer) {
            elapsed = Math.max(0L, now - previewStartedAt) % DURATION_MS;
        } else {
            elapsed = Math.max(0L, Math.min(DURATION_MS, now - startedAt));
        }
        float angle = sampleCatmullRom(elapsed);
        return new float[] { 0F, 0F, (float) Math.toRadians(angle) };
    }

    /** Backwards-compatible accessor for callers that need the live emote frame. */
    public static float[] getRightArmRotation() {
        return getRightArmRotation(null);
    }

    private static float sampleCatmullRom(long timeMs) {
        int segment = 0;
        while (segment < KEYFRAME_TIMES.length - 2 && timeMs > KEYFRAME_TIMES[segment + 1]) {
            segment++;
        }

        long start = KEYFRAME_TIMES[segment];
        long end = KEYFRAME_TIMES[segment + 1];
        float t = end == start ? 0F : (timeMs - start) / (float) (end - start);
        float p0 = RIGHT_ARM_Z_DEGREES[Math.max(0, segment - 1)];
        float p1 = RIGHT_ARM_Z_DEGREES[segment];
        float p2 = RIGHT_ARM_Z_DEGREES[segment + 1];
        float p3 = RIGHT_ARM_Z_DEGREES[Math.min(RIGHT_ARM_Z_DEGREES.length - 1, segment + 2)];

        float t2 = t * t;
        float t3 = t2 * t;
        return 0.5F * ((2F * p1)
                + (-p0 + p2) * t
                + (2F * p0 - 5F * p1 + 4F * p2 - p3) * t2
                + (-p0 + 3F * p1 - 3F * p2 + p3) * t3);
    }
}
