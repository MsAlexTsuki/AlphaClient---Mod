package com.alpharip.staffmod.Cosmetics.System;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

/** Submits a loaded cosmetic OBJ mesh to Minecraft 1.8.9's tessellator. */
public final class CosmeticObjModelRenderer {
    private CosmeticObjModelRenderer() { }

    /** Renders a normal texture using the model's original 0..1 UV coordinates. */
    public static void render(CosmeticObjModel model) {
        render(model, 0.0F, 1.0F, 0.0F, 1.0F);
    }

    /** Renders one frame region from a texture atlas. */
    public static void render(CosmeticObjModel model, float minU, float maxU, float minV, float maxV) {
        if (model == null || model.getTriangleCount() == 0) return;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(4, DefaultVertexFormats.POSITION_TEX_NORMAL);
        for (CosmeticObjModel.Triangle triangle : model.getTriangles()) {
            addVertex(worldRenderer, triangle.getFirst(), minU, maxU, minV, maxV);
            addVertex(worldRenderer, triangle.getSecond(), minU, maxU, minV, maxV);
            addVertex(worldRenderer, triangle.getThird(), minU, maxU, minV, maxV);
        }
        tessellator.draw();
    }

    private static void addVertex(WorldRenderer worldRenderer, CosmeticObjModel.Vertex vertex,
                                  float minU, float maxU, float minV, float maxV) {
        float u = minU + vertex.getU() * (maxU - minU);
        float v = minV + vertex.getV() * (maxV - minV);
        worldRenderer.pos(vertex.getX(), vertex.getY(), vertex.getZ())
                .tex(u, v)
                .normal(vertex.getNormalX(), vertex.getNormalY(), vertex.getNormalZ())
                .endVertex();
    }
}
