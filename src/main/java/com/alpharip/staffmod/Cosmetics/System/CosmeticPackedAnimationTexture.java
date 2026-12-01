package com.alpharip.staffmod.Cosmetics.System;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;

/** Sequential decoder for Alpha's delta-compressed cape animation format. */
public final class CosmeticPackedAnimationTexture {
    private static final int MAGIC = 0x41434150; // "ACAP"
    private static final int VERSION = 1;
    private final ResourceLocation packLocation;
    private final IResourceManager resourceManager;
    private final int width;
    private final int height;
    private final int frameCount;
    private final int[] decodedPixels;
    private final byte[] frameBytes;
    private final DynamicTexture frameTexture;
    private final ResourceLocation textureLocation;
    private DataInputStream frameInput;
    private int decodedFrame = -1;
    private int uploadedFrame = -1;

    public CosmeticPackedAnimationTexture(String packResource, int expectedFrameCount,
                                           IResourceManager resourceManager, TextureManager textureManager)
            throws IOException {
        if (packResource == null || resourceManager == null || textureManager == null) {
            throw new IllegalArgumentException("Cape pack resource managers cannot be null.");
        }
        this.packLocation = new ResourceLocation(packResource);
        this.resourceManager = resourceManager;
        DecoderState state = openDecoder();
        if (state.frameCount != expectedFrameCount || state.width < 1 || state.height < 1
                || state.width > 4096 || state.height > 4096) {
            state.input.close();
            throw new IOException("Cape pack header does not match catalog metadata: " + packResource);
        }
        this.width = state.width;
        this.height = state.height;
        this.frameCount = state.frameCount;
        this.frameInput = state.input;
        this.decodedPixels = new int[width * height];
        this.frameBytes = new byte[width * height * 4];
        this.frameTexture = new DynamicTexture(width, height);
        String textureName = "alphaclient_cape_pack_" + packResource.replaceAll("[^a-zA-Z0-9_]", "_");
        this.textureLocation = textureManager.getDynamicTextureLocation(textureName, frameTexture);
    }

    /** Decodes forward to the requested frame and binds the reusable texture. */
    public void bindFrame(int requestedFrame, TextureManager textureManager) throws IOException {
        int targetFrame = Math.floorMod(requestedFrame, frameCount);
        if (targetFrame < decodedFrame) resetDecoder();
        while (decodedFrame < targetFrame) {
            frameInput.readFully(frameBytes);
            for (int pixel = 0, offset = 0; pixel < decodedPixels.length; pixel++, offset += 4) {
                int delta = ((frameBytes[offset] & 255) << 24)
                        | ((frameBytes[offset + 1] & 255) << 16)
                        | ((frameBytes[offset + 2] & 255) << 8)
                        | (frameBytes[offset + 3] & 255);
                if (decodedFrame < 0) decodedPixels[pixel] = delta;
                else decodedPixels[pixel] ^= delta;
            }
            decodedFrame++;
        }
        if (uploadedFrame != decodedFrame) {
            System.arraycopy(decodedPixels, 0, frameTexture.getTextureData(), 0, decodedPixels.length);
            frameTexture.updateDynamicTexture();
            uploadedFrame = decodedFrame;
        }
        textureManager.bindTexture(textureLocation);
    }

    private void resetDecoder() throws IOException {
        closeDecoder();
        DecoderState state = openDecoder();
        frameInput = state.input;
        decodedFrame = -1;
        uploadedFrame = -1;
        java.util.Arrays.fill(decodedPixels, 0);
    }

    private DecoderState openDecoder() throws IOException {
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
                    || packFrameCount < 2 || packWidth > 4096 || packHeight > 4096) {
                throw new IOException("Invalid Alpha cape pack header: " + packLocation);
            }
            return new DecoderState(new DataInputStream(new InflaterInputStream(raw)),
                    packWidth, packHeight, packFrameCount);
        } catch (IOException exception) {
            raw.close();
            throw exception;
        }
    }

    private void closeDecoder() {
        if (frameInput != null) {
            try {
                frameInput.close();
            } catch (IOException ignored) {
            }
            frameInput = null;
        }
    }

    public void dispose(TextureManager textureManager) {
        closeDecoder();
        if (textureManager != null) textureManager.deleteTexture(textureLocation);
    }

    private static final class DecoderState {
        private final DataInputStream input;
        private final int width;
        private final int height;
        private final int frameCount;
        private DecoderState(DataInputStream input, int width, int height, int frameCount) {
            this.input = input;
            this.width = width;
            this.height = height;
            this.frameCount = frameCount;
        }
    }
}
