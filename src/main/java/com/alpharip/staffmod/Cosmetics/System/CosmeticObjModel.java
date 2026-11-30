package com.alpharip.staffmod.Cosmetics.System;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Immutable triangle mesh loaded from a Wavefront OBJ resource.
 *
 * Geometry is renderer-independent. The model stores positions, UV coordinates
 * and normals; a renderer is responsible for binding the cosmetic texture and
 * submitting the triangles to Minecraft's render pipeline.
 */
public final class CosmeticObjModel {
    private final List<Triangle> triangles;

    CosmeticObjModel(List<Triangle> triangles) {
        if (triangles == null || triangles.isEmpty()) {
            throw new IllegalArgumentException("A cosmetic OBJ model must contain at least one face.");
        }
        this.triangles = Collections.unmodifiableList(new ArrayList<Triangle>(triangles));
    }

    public List<Triangle> getTriangles() {
        return triangles;
    }

    public int getTriangleCount() {
        return triangles.size();
    }

    public static final class Triangle {
        private final Vertex first;
        private final Vertex second;
        private final Vertex third;

        Triangle(Vertex first, Vertex second, Vertex third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public Vertex getFirst() { return first; }
        public Vertex getSecond() { return second; }
        public Vertex getThird() { return third; }
    }

    public static final class Vertex {
        private final float x;
        private final float y;
        private final float z;
        private final float u;
        private final float v;
        private final float normalX;
        private final float normalY;
        private final float normalZ;

        Vertex(float x, float y, float z, float u, float v,
               float normalX, float normalY, float normalZ) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.u = u;
            this.v = v;
            this.normalX = normalX;
            this.normalY = normalY;
            this.normalZ = normalZ;
        }

        public float getX() { return x; }
        public float getY() { return y; }
        public float getZ() { return z; }
        public float getU() { return u; }
        public float getV() { return v; }
        public float getNormalX() { return normalX; }
        public float getNormalY() { return normalY; }
        public float getNormalZ() { return normalZ; }
    }
}
