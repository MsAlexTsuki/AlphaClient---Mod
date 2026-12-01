package com.alpharip.staffmod.Cosmetics.System;

import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;

/**
 * Pre-decodes a packed cape animation on a daemon worker thread.
 * OpenGL texture uploads remain on Minecraft's render thread.
 */
public final class CosmeticPackedAnimationTexture {
    private static final int MAGIC = 0x41434150; // "ACAP"
    private static final int VERSION = 1;
    private static final long MAX_DECODED_BYTES = 64L * 1024L * 1024L;

    private final ResourceLocation packLocation;
    private final IResourceManager resourceManager;
    private final File packFile;
    private final int width;
    private final int height;
    private final int frameCount;
    private final DynamicTexture frameTexture;
    private final ResourceLocation textureLocation;

    private volatile int[][] decodedFrames;
    private volatile boolean disposed;
    private volatile boolean loadFailed;
    private int uploadedFrame = -1;

    public CosmeticPackedAnimationTexture(String packResource, int expectedFrameCount,
                                           IResourceManager resourceManager, TextureManager textureManager)
            throws IOException {
        if (packResource == null || resourceManager == null || textureManager == null) {
            throw new IllegalArgumentException("Cape pack resource managers cannot be null.");
        }
        this.packLocation = new ResourceLocation(packResource);
        this.resourceManager = resourceManager;
        this.packFile = null;

        IResource resource = resourceManager.getResource(packLocation);
        InputStream raw = resource.getInputStream();
        try {
            DataInputStream header = new DataInputStream(raw);
            int magic = header.readInt();
            int version = header.readInt();
            int packWidth = header.readInt();
            int packHeight = header.readInt();
            int packFrameCount = header.readInt();
            if (magic != MAGIC || version != VERSION || packWidth < 1 || packHeight < 1
                    || packWidth > 4096 || packHeight > 4096 || packFrameCount != expectedFrameCount) {
                throw new IOException("Invalid Alpha cape pack header or catalog frame count: " + packResource);
            }
            long decodedBytes = (long) packWidth * (long) packHeight * (long) packFrameCount * 4L;
            if (decodedBytes > MAX_DECODED_BYTES) {
                throw new IOException("Cape animation exceeds the decoded memory limit: " + packResource);
            }
            this.width = packWidth;
            this.height = packHeight;
            this.frameCount = packFrameCount;
        } finally {
            raw.close();
        }

        this.frameTexture = new DynamicTexture(width, height);
        String textureName = "alphaclient_cape_pack_" + packResource.replaceAll("[^a-zA-Z0-9_]", "_");
        this.textureLocation = textureManager.getDynamicTextureLocation(textureName, frameTexture);

        Thread decoder = new Thread(new Runnable() {
            @Override
            public void run() {
                decodeAnimation();
            }
        }, "AlphaClient-CapeDecoder");
        decoder.setDaemon(true);
        decoder.start();
    }

    /** Loads a packed animation from the external cosmetics disk cache. */
    public CosmeticPackedAnimationTexture(File packFile, int expectedFrameCount,
                                           TextureManager textureManager) throws IOException {
        if (packFile == null || !packFile.isFile() || textureManager == null) {
            throw new IllegalArgumentException("External cape pack file or texture manager is unavailable.");
        }
        this.packFile = packFile;
        this.packLocation = null;
        this.resourceManager = null;
        try (InputStream raw = new FileInputStream(packFile)) {
            DataInputStream header = new DataInputStream(raw);
            int magic = header.readInt();
            int version = header.readInt();
            int packWidth = header.readInt();
            int packHeight = header.readInt();
            int packFrameCount = header.readInt();
            if (magic != MAGIC || version != VERSION || packWidth < 1 || packHeight < 1
                    || packWidth > 4096 || packHeight > 4096 || packFrameCount != expectedFrameCount) {
                throw new IOException("Invalid external Alpha cape pack header or catalog frame count: " + packFile);
            }
            long decodedBytes = (long) packWidth * (long) packHeight * (long) packFrameCount * 4L;
            if (decodedBytes > MAX_DECODED_BYTES) {
                throw new IOException("External cape animation exceeds the decoded memory limit: " + packFile);
            }
            this.width = packWidth;
            this.height = packHeight;
            this.frameCount = packFrameCount;
        }
        this.frameTexture = new DynamicTexture(width, height);
        String textureName = "alphaclient_external_cape_pack_" + packFile.getName().replaceAll("[^a-zA-Z0-9_]", "_");
        this.textureLocation = textureManager.getDynamicTextureLocation(textureName, frameTexture);
        Thread decoder = new Thread(new Runnable() {
            @Override public void run() { decodeAnimation(); }
        }, "AlphaClient-CapeDecoder");
        decoder.setDaemon(true);
        decoder.start();
    }
    /**
     * Binds a pre-decoded frame. This method never decompresses data or waits
     * for the worker; a not-yet-ready animation is skipped briefly.
     */
    public boolean bindFrame(int requestedFrame, TextureManager textureManager) {
        int[][] frames = decodedFrames;
        if (disposed || frames == null) return false;

        int targetFrame = Math.floorMod(requestedFrame, frameCount);
        if (uploadedFrame != targetFrame) {
            int[] pixels = frames[targetFrame];
            System.arraycopy(pixels, 0, frameTexture.getTextureData(), 0, pixels.length);
            frameTexture.updateDynamicTexture();
            uploadedFrame = targetFrame;
        }

        textureManager.bindTexture(textureLocation);
        return true;
    }

    private void decodeAnimation() {
        try {
            InputStream raw = packFile != null
                    ? new FileInputStream(packFile)
                    : resourceManager.getResource(packLocation).getInputStream();
            try {
                DataInputStream header = new DataInputStream(raw);
                header.readInt(); // magic, validated on the render thread before the worker starts
                header.readInt(); // format version
                header.readInt(); // width
                header.readInt(); // height
                header.readInt(); // frame count
                DataInputStream compressed = new DataInputStream(new InflaterInputStream(raw));

                int pixelCount = width * height;
                byte[] frameBytes = new byte[pixelCount * 4];
                int[][] frames = new int[frameCount][];
                int[] previousPixels = null;

                for (int frame = 0; frame < frameCount; frame++) {
                    if (disposed) return;
                    compressed.readFully(frameBytes);

                    int[] pixels = previousPixels == null
                            ? new int[pixelCount] : previousPixels.clone();
                    for (int pixel = 0, offset = 0; pixel < pixelCount; pixel++, offset += 4) {
                        int delta = ((frameBytes[offset] & 255) << 24)
                                | ((frameBytes[offset + 1] & 255) << 16)
                                | ((frameBytes[offset + 2] & 255) << 8)
                                | (frameBytes[offset + 3] & 255);
                        if (previousPixels == null) pixels[pixel] = delta;
                        else pixels[pixel] ^= delta;
                    }
                    frames[frame] = pixels;
                    previousPixels = pixels;
                }

                if (!disposed) decodedFrames = frames;
            } finally {
                raw.close();
            }
        } catch (Exception exception) {
            if (!disposed && !loadFailed) {
                loadFailed = true;
                System.err.println("[AlphaClient] Could not decode cape animation pack "
                        + (packFile != null ? packFile : packLocation) + ": " + exception.getMessage());
            }
        }
    }

    public void dispose(TextureManager textureManager) {
        disposed = true;
        decodedFrames = null;
        if (textureManager != null) textureManager.deleteTexture(textureLocation);
    }
}
