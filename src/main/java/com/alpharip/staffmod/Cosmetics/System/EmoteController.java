package com.alpharip.staffmod.Cosmetics.System;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

/**
 * Plays local one-shot player emotes and restores the camera mode that was
 * active before playback. Wave and Fly are sampled from their Blockbench
 * Catmull-Rom keyframes.
 */
public final class EmoteController {
    private static final long WAVE_DURATION_MS = 2400L;
    private static final long FLY_DURATION_MS = 3600L;

    private static final long[] WAVE_KEYFRAME_TIMES = {
            0L, 350L, 600L, 850L, 1100L, 1350L, 1600L, 1850L, 2100L, 2400L
    };
    private static final float[] WAVE_RIGHT_ARM_Z = {
            0F, 125F, 148F, 105F, 148F, 105F, 148F, 110F, 60F, 0F
    };

    private static final long[] FLY_ROOT_TIMES = { 0L, 400L, 600L, 2000L, 2400L, 2800L, 3600L };
    private static final float[] FLY_ROOT_Y = { 0F, 0F, -1F, 16F, 17F, 16F, 0F };

    private static final long[] FLY_ARM_TIMES = { 0L, 300L };
    private static final float[] FLY_RIGHT_ARM_Z = { 0F, 93.6F };
    private static final float[] FLY_LEFT_ARM_Z = { 0F, -93.6F };

    private static final long[] FLY_HEAD_TIMES = { 0L, 600L, 2800L, 3600L };
    private static final float[] FLY_HEAD_X = { 0F, 20F, 20F, 0F };

    private static final long[] FLY_LEG_TIMES = { 0L, 600L, 1200L, 2800L, 3600L };
    private static final float[] FLY_RIGHT_LEG_X = { 0F, 0F, -6F, -6F, 0F };
    private static final float[] FLY_LEFT_LEG_X = { 0F, 0F, -2F, -2F, 0F };

    private static volatile boolean playing;
    private static volatile long startedAt;
    private static volatile String playingEmoteId;
    private static volatile EntityPlayer previewPlayer;
    private static volatile String previewEmoteId;
    private static volatile long previewStartedAt;
    private static int originalCameraMode = -1;

    private EmoteController() { }

    public static synchronized boolean startWave() {
        return startEmote("wave");
    }

    /** Returns whether an emote is one of the built-in, locally available emotes. */
    public static boolean isBuiltInEmote(String emoteId) {
        String id = normalize(emoteId);
        return "wave".equals(id) || "fly".equals(id);
    }

    /** Starts a registered emote supported by the local animation controller. */
    public static synchronized boolean startEmote(String emoteId) {
        String id = normalize(emoteId);
        if (!isBuiltInEmote(id)) return false;

        Minecraft minecraft = Minecraft.getMinecraft();
        if (playing || minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null) {
            return false;
        }

        originalCameraMode = minecraft.gameSettings.thirdPersonView;
        if (originalCameraMode == 0) {
            minecraft.gameSettings.thirdPersonView = 1;
        }
        startedAt = System.currentTimeMillis();
        playingEmoteId = id;
        playing = true;
        return true;
    }

    public static synchronized void tick(Minecraft minecraft) {
        if (!playing) return;
        if (minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null
                || elapsedSince(startedAt) >= getDuration(playingEmoteId)) {
            stopAndRestoreCamera(minecraft);
        }
    }

    public static synchronized void stopAndRestoreCamera(Minecraft minecraft) {
        if (!playing && originalCameraMode < 0) return;
        playing = false;
        playingEmoteId = null;
        if (minecraft != null && minecraft.gameSettings != null && originalCameraMode >= 0) {
            minecraft.gameSettings.thirdPersonView = originalCameraMode;
        }
        originalCameraMode = -1;
    }

    public static boolean isPlaying() {
        return playing && elapsedSince(startedAt) < getDuration(playingEmoteId);
    }

    /** Starts or maintains an animation on the isolated Cosmetics preview player. */
    public static synchronized void beginPreview(EntityPlayer entity, String emoteId) {
        String id = normalize(emoteId);
        if (entity == null || !isBuiltInEmote(id)) {
            clearPreview();
            return;
        }
        if (previewPlayer != entity || !id.equals(previewEmoteId)) {
            previewStartedAt = System.currentTimeMillis();
        }
        previewPlayer = entity;
        previewEmoteId = id;
    }

    /** Clears the temporary Cosmetics preview animation without affecting live playback. */
    public static synchronized void clearPreview() {
        previewPlayer = null;
        previewEmoteId = null;
        previewStartedAt = 0L;
    }

    public static boolean isPlayingLocal(EntityPlayer entity) {
        if (entity == null) return false;

        if (entity == previewPlayer && previewEmoteId != null) {
            return isPreviewActive(previewEmoteId, previewStartedAt);
        }

        Minecraft minecraft = Minecraft.getMinecraft();
        return isPlaying() && minecraft != null && minecraft.thePlayer != null
                && minecraft.thePlayer.getUniqueID().equals(entity.getUniqueID());
    }

    /** True only while the selected built-in emote is active on this preview entity. */
    private static boolean isPreviewActive(String emoteId, long startTime) {
        long elapsed = elapsedSince(startTime);
        return "wave".equals(emoteId) || elapsed < getDuration(emoteId);
    }

    /**
     * Returns the model pose as radians and model pixels:
     * [rightArmX,Y,Z, leftArmX,Y,Z, headX,Y,Z, rightLegX,Y,Z,
     *  leftLegX,Y,Z, rootYOffsetPixels].
     */
    public static float[] getModelPose(EntityPlayer entity) {
        String emoteId;
        long elapsed;
        if (entity != null && entity == previewPlayer && previewEmoteId != null) {
            emoteId = previewEmoteId;
            elapsed = elapsedSince(previewStartedAt);
        } else {
            emoteId = playingEmoteId;
            elapsed = elapsedSince(startedAt);
        }

        float[] pose = new float[16];
        if ("wave".equals(emoteId)) {
            long waveTime = elapsed % WAVE_DURATION_MS;
            pose[2] = (float) Math.toRadians(
                    sampleCatmullRom(WAVE_KEYFRAME_TIMES, WAVE_RIGHT_ARM_Z, waveTime));
            return pose;
        }
        if (!"fly".equals(emoteId)) return pose;

        long flyTime = Math.min(FLY_DURATION_MS, elapsed);
        pose[2] = (float) Math.toRadians(
                sampleCatmullRom(FLY_ARM_TIMES, FLY_RIGHT_ARM_Z, flyTime));
        pose[5] = (float) Math.toRadians(
                sampleCatmullRom(FLY_ARM_TIMES, FLY_LEFT_ARM_Z, flyTime));
        pose[6] = (float) Math.toRadians(
                sampleCatmullRom(FLY_HEAD_TIMES, FLY_HEAD_X, flyTime));
        pose[9] = (float) Math.toRadians(
                sampleCatmullRom(FLY_LEG_TIMES, FLY_RIGHT_LEG_X, flyTime));
        pose[12] = (float) Math.toRadians(
                sampleCatmullRom(FLY_LEG_TIMES, FLY_LEFT_LEG_X, flyTime));
        pose[15] = sampleCatmullRom(FLY_ROOT_TIMES, FLY_ROOT_Y, flyTime);
        return pose;
    }

    /** Backwards-compatible accessor for callers that need the live right-arm frame. */
    public static float[] getRightArmRotation(EntityPlayer entity) {
        float[] pose = getModelPose(entity);
        return new float[] { pose[0], pose[1], pose[2] };
    }

    public static float[] getRightArmRotation() {
        return getRightArmRotation(null);
    }

    public static boolean isFlyLocal(EntityPlayer entity) {
        if (entity == null || !isPlayingLocal(entity)) return false;
        if (entity == previewPlayer) return "fly".equals(previewEmoteId);
        return "fly".equals(playingEmoteId);
    }

    private static long getDuration(String emoteId) {
        return "fly".equals(emoteId) ? FLY_DURATION_MS : WAVE_DURATION_MS;
    }

    private static long elapsedSince(long startTime) {
        return Math.max(0L, System.currentTimeMillis() - startTime);
    }

    private static String normalize(String id) {
        return id == null ? "" : id.trim().toLowerCase(java.util.Locale.ROOT);
    }

    private static float sampleCatmullRom(long[] times, float[] values, long timeMs) {
        if (times.length == 0 || values.length == 0) return 0F;
        if (timeMs <= times[0]) return values[0];
        if (timeMs >= times[times.length - 1]) return values[values.length - 1];

        int segment = 0;
        while (segment < times.length - 2 && timeMs > times[segment + 1]) {
            segment++;
        }

        long start = times[segment];
        long end = times[segment + 1];
        float t = end == start ? 0F : (timeMs - start) / (float) (end - start);
        float p0 = values[Math.max(0, segment - 1)];
        float p1 = values[segment];
        float p2 = values[segment + 1];
        float p3 = values[Math.min(values.length - 1, segment + 2)];

        float t2 = t * t;
        float t3 = t2 * t;
        return 0.5F * ((2F * p1)
                + (-p0 + p2) * t
                + (2F * p0 - 5F * p1 + 4F * p2 - p3) * t2
                + (-p0 + 3F * p1 - 3F * p2 + p3) * t3);
    }
}
