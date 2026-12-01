package com.alpharip.staffmod.Cosmetics.System;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

/**
 * Submits a loaded cosmetic OBJ mesh to Minecraft 1.8.9's tessellator.
 *
 * The caller is responsible for binding the cosmetic texture and applying the
 * required OpenGL transform/state before invoking this method.
 */
public final class CosmeticObjModelRenderer {
    private CosmeticObjModelRenderer() {
    }

    public static void render(CosmeticObjModel model) {
        if (model == null || model.getTriangleCount() == 0) return;

        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(4, DefaultVertexFormats.POSITION_TEX_NORMAL);

        for (CosmeticObjModel.Triangle triangle : model.getTriangles()) {
            addVertex(worldRenderer, triangle.getFirst());
            addVertex(worldRenderer, triangle.getSecond());
            addVertex(worldRenderer, triangle.getThird());
        }

        tessellator.draw();
    }

    private static void addVertex(WorldRenderer worldRenderer, CosmeticObjModel.Vertex vertex) {
        worldRenderer.pos(vertex.getX(), vertex.getY(), vertex.getZ())
                .tex(vertex.getU(), vertex.getV())
                .normal(vertex.getNormalX(), vertex.getNormalY(), vertex.getNormalZ())
                .endVertex();
    }
}
