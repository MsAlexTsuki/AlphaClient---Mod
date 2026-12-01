package com.alpharip.staffmod.Cosmetics.System;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/** Holds one cape atlas in CPU memory and reuses one GPU texture for its current frame. */
public final class CosmeticAtlasTexture {
    private final BufferedImage atlas;
    private final int columns;
    private final int frameCount;
    private final int frameWidth;
    private final int frameHeight;
    private final DynamicTexture frameTexture;
    private final ResourceLocation textureLocation;
    private int uploadedFrame = -1;

    public CosmeticAtlasTexture(String atlasResource, int columns, int rows, int frameCount,
                                IResourceManager resourceManager, TextureManager textureManager)
            throws IOException {
        if (atlasResource == null || resourceManager == null || textureManager == null
                || columns < 1 || rows < 1 || frameCount < 2 || frameCount > columns * rows) {
            throw new IllegalArgumentException("Invalid cosmetic atlas configuration.");
        }
        this.columns = columns;
        this.frameCount = frameCount;
        IResource resource = resourceManager.getResource(new ResourceLocation(atlasResource));
        try (InputStream input = resource.getInputStream()) {
            BufferedImage loaded = ImageIO.read(input);
            if (loaded == null || loaded.getWidth() % columns != 0 || loaded.getHeight() % rows != 0) {
                throw new IOException("Cosmetic atlas has invalid image dimensions: " + atlasResource);
            }
            this.atlas = loaded;
        }
        this.frameWidth = atlas.getWidth() / columns;
        this.frameHeight = atlas.getHeight() / rows;
        if (frameWidth < 1 || frameHeight < 1) throw new IOException("Cosmetic atlas contains empty frames.");
        this.frameTexture = new DynamicTexture(frameWidth, frameHeight);
        String textureName = "alphaclient_cape_" + atlasResource.replaceAll("[^a-zA-Z0-9_]", "_");
        this.textureLocation = textureManager.getDynamicTextureLocation(textureName, frameTexture);
    }

    /** Uploads the requested frame only when its index changes. */
    public void bindFrame(int frameIndex, TextureManager textureManager) {
        int safeFrame = Math.floorMod(frameIndex, frameCount);
        if (safeFrame != uploadedFrame) {
            int column = safeFrame % columns;
            int row = safeFrame / columns;
            int originX = column * frameWidth;
            int originY = row * frameHeight;
            int[] pixels = frameTexture.getTextureData();
            for (int y = 0; y < frameHeight; y++) {
                for (int x = 0; x < frameWidth; x++) {
                    pixels[y * frameWidth + x] = atlas.getRGB(originX + x, originY + y);
                }
            }
            frameTexture.updateDynamicTexture();
            uploadedFrame = safeFrame;
        }
        textureManager.bindTexture(textureLocation);
    }

    /** Half-texel inset prevents sampling pixels from adjacent atlas frames. */
    public float[] getUvBounds(int frameIndex) {
        int safeFrame = Math.floorMod(frameIndex, frameCount);
        int column = safeFrame % columns;
        int row = safeFrame / columns;
        float minU = (column * frameWidth + 0.5F) / (float) atlas.getWidth();
        float maxU = ((column + 1) * frameWidth - 0.5F) / (float) atlas.getWidth();
        float minV = (row * frameHeight + 0.5F) / (float) atlas.getHeight();
        float maxV = ((row + 1) * frameHeight - 0.5F) / (float) atlas.getHeight();
        return new float[] { minU, maxU, minV, maxV };
    }

    public void dispose(TextureManager textureManager) {
        if (textureManager != null) textureManager.deleteTexture(textureLocation);
    }
}
