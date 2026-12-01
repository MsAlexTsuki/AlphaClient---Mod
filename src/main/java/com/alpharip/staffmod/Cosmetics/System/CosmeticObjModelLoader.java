package com.alpharip.staffmod.Cosmetics.System;

import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

import java.io.BufferedReader;\nimport java.io.File;\nimport java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Loads Wavefront OBJ cosmetic meshes from Minecraft's resource system.
 *
 * Supported OBJ records: v, vt, vn and f. Polygon faces are triangulated.
 * Material libraries are intentionally not parsed: each cosmetic definition
 * supplies one texture resource independently.
 */
public final class CosmeticObjModelLoader {
    private static final Map<ResourceLocation, CosmeticObjModel> CACHE =
            new HashMap<ResourceLocation, CosmeticObjModel>();
    private static final Map<String, CosmeticObjModel> FILE_CACHE =
            new HashMap<String, CosmeticObjModel>();

    private CosmeticObjModelLoader() {
    }

    /**
     * Loads and caches an OBJ mesh. The resource must be inside a Minecraft
     * resource namespace and use the .obj extension.
     */
    public static synchronized CosmeticObjModel load(String modelResource, IResourceManager resourceManager)
            throws IOException {
        if (modelResource == null || modelResource.trim().isEmpty()) {
            throw new IllegalArgumentException("Cosmetic OBJ resource cannot be empty.");
        }
        if (resourceManager == null) {
            throw new IllegalArgumentException("Minecraft resource manager cannot be null.");
        }

        ResourceLocation location = new ResourceLocation(modelResource.trim());
        if (!location.getResourcePath().toLowerCase(Locale.ROOT).endsWith(".obj")) {
            throw new IllegalArgumentException("Cosmetic model resource must point to a .obj file: " + modelResource);
        }

        CosmeticObjModel cached = CACHE.get(location);
        if (cached != null) return cached;

        IResource resource = resourceManager.getResource(location);
        try (InputStream input = resource.getInputStream()) {
            CosmeticObjModel model = parse(input, location.toString());
            CACHE.put(location, model);
            return model;
        }
    }

    /** Loads and caches an OBJ mesh from the external cosmetics disk cache. */
    public static synchronized CosmeticObjModel load(File modelFile) throws IOException {
        if (modelFile == null || !modelFile.isFile()
                || !modelFile.getName().toLowerCase(Locale.ROOT).endsWith(".obj")) {
            throw new IOException("External cosmetic OBJ file is missing or invalid: " + modelFile);
        }
        String key = modelFile.getCanonicalPath() + ":" + modelFile.lastModified() + ":" + modelFile.length();
        CosmeticObjModel cached = FILE_CACHE.get(key);
        if (cached != null) return cached;
        try (InputStream input = new FileInputStream(modelFile)) {
            CosmeticObjModel model = parse(input, modelFile.getAbsolutePath());
            FILE_CACHE.put(key, model);
            return model;
        }
    }

    /** Clears cached meshes after a resource-pack reload. */
    public static synchronized void clearCache() {
        CACHE.clear();\n        FILE_CACHE.clear();
    }

    static CosmeticObjModel parse(InputStream input, String sourceName) throws IOException {
        if (input == null) throw new IllegalArgumentException("OBJ input stream cannot be null.");

        List<float[]> positions = new ArrayList<float[]>();
        List<float[]> textureCoordinates = new ArrayList<float[]>();
        List<float[]> normals = new ArrayList<float[]>();
        List<CosmeticObjModel.Triangle> triangles = new ArrayList<CosmeticObjModel.Triangle>();

        BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        String line;
        int lineNumber = 0;
        while ((line = reader.readLine()) != null) {
            lineNumber++;
            int comment = line.indexOf('#');
            if (comment >= 0) line = line.substring(0, comment);
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String record = parts[0];
            try {
                if ("v".equals(record)) {
                    requireComponents(parts, 4, sourceName, lineNumber, "vertex");
                    positions.add(new float[] {
                            parseFloat(parts[1]), parseFloat(parts[2]), parseFloat(parts[3])
                    });
                } else if ("vt".equals(record)) {
                    requireComponents(parts, 3, sourceName, lineNumber, "texture coordinate");
                    textureCoordinates.add(new float[] {
                            parseFloat(parts[1]), parseFloat(parts[2])
                    });
                } else if ("vn".equals(record)) {
                    requireComponents(parts, 4, sourceName, lineNumber, "normal");
                    normals.add(new float[] {
                            parseFloat(parts[1]), parseFloat(parts[2]), parseFloat(parts[3])
                    });
                } else if ("f".equals(record)) {
                    if (parts.length < 4) {
                        throw parseError(sourceName, lineNumber, "face must contain at least three vertices");
                    }

                    FaceVertex[] face = new FaceVertex[parts.length - 1];
                    for (int i = 1; i < parts.length; i++) {
                        face[i - 1] = parseFaceVertex(parts[i], positions.size(),
                                textureCoordinates.size(), normals.size(), sourceName, lineNumber);
                    }

                    // OBJ faces can contain more than three vertices. Fan triangulation
                    // preserves the original winding order.
                    for (int i = 1; i < face.length - 1; i++) {
                        triangles.add(createTriangle(face[0], face[i], face[i + 1],
                                positions, textureCoordinates, normals));
                    }
                }
                // Object/group/material/smoothing declarations do not change the
                // single-mesh, single-texture geometry represented by this loader.
            } catch (NumberFormatException exception) {
                throw parseError(sourceName, lineNumber, "invalid numeric value");
            } catch (IndexOutOfBoundsException exception) {
                throw parseError(sourceName, lineNumber, "face references a missing vertex, UV or normal");
            }
        }

        if (triangles.isEmpty()) {
            throw new IOException("Cosmetic OBJ contains no faces: " + sourceName);
        }
        return new CosmeticObjModel(triangles);
    }

    private static FaceVertex parseFaceVertex(String token, int positionCount, int uvCount, int normalCount,
                                               String sourceName, int lineNumber) throws IOException {
        String[] indices = token.split("/", -1);
        if (indices.length > 3 || indices[0].isEmpty()) {
            throw parseError(sourceName, lineNumber, "invalid face vertex '" + token + "'");
        }

        int position = resolveIndex(indices[0], positionCount, sourceName, lineNumber);
        int uv = indices.length > 1 && !indices[1].isEmpty()
                ? resolveIndex(indices[1], uvCount, sourceName, lineNumber) : -1;
        int normal = indices.length > 2 && !indices[2].isEmpty()
                ? resolveIndex(indices[2], normalCount, sourceName, lineNumber) : -1;
        return new FaceVertex(position, uv, normal);
    }

    private static int resolveIndex(String value, int size, String sourceName, int lineNumber) throws IOException {
        int raw;
        try {
            raw = Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw parseError(sourceName, lineNumber, "invalid OBJ index '" + value + "'");
        }
        if (raw == 0) throw parseError(sourceName, lineNumber, "OBJ indices cannot be zero");

        int resolved = raw > 0 ? raw - 1 : size + raw;
        if (resolved < 0 || resolved >= size) {
            throw parseError(sourceName, lineNumber, "OBJ index is outside the available data");
        }
        return resolved;
    }

    private static CosmeticObjModel.Triangle createTriangle(FaceVertex a, FaceVertex b, FaceVertex c,
                                                              List<float[]> positions,
                                                              List<float[]> textureCoordinates,
                                                              List<float[]> normals) {
        float[] pa = positions.get(a.position);
        float[] pb = positions.get(b.position);
        float[] pc = positions.get(c.position);

        float abx = pb[0] - pa[0], aby = pb[1] - pa[1], abz = pb[2] - pa[2];
        float acx = pc[0] - pa[0], acy = pc[1] - pa[1], acz = pc[2] - pa[2];
        float nx = aby * acz - abz * acy;
        float ny = abz * acx - abx * acz;
        float nz = abx * acy - aby * acx;
        float length = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
        if (length > 0.000001F) {
            nx /= length;
            ny /= length;
            nz /= length;
        } else {
            nx = 0.0F;
            ny = 1.0F;
            nz = 0.0F;
        }

        return new CosmeticObjModel.Triangle(
                createVertex(a, positions, textureCoordinates, normals, nx, ny, nz),
                createVertex(b, positions, textureCoordinates, normals, nx, ny, nz),
                createVertex(c, positions, textureCoordinates, normals, nx, ny, nz));
    }

    private static CosmeticObjModel.Vertex createVertex(FaceVertex ref, List<float[]> positions,
                                                          List<float[]> textureCoordinates, List<float[]> normals,
                                                          float faceNormalX, float faceNormalY, float faceNormalZ) {
        float[] position = positions.get(ref.position);
        float u = 0.0F, v = 0.0F;
        if (ref.uv >= 0) {
            float[] uv = textureCoordinates.get(ref.uv);
            u = uv[0];
            v = uv[1];
        }

        float nx = faceNormalX, ny = faceNormalY, nz = faceNormalZ;
        if (ref.normal >= 0) {
            float[] normal = normals.get(ref.normal);
            nx = normal[0];
            ny = normal[1];
            nz = normal[2];
        }

        return new CosmeticObjModel.Vertex(position[0], position[1], position[2],
                u, v, nx, ny, nz);
    }

    private static float parseFloat(String value) {
        float parsed = Float.parseFloat(value);
        if (Float.isNaN(parsed) || Float.isInfinite(parsed)) {
            throw new NumberFormatException("Non-finite OBJ value");
        }
        return parsed;
    }

    private static void requireComponents(String[] parts, int minimum, String sourceName,
                                         int lineNumber, String kind) throws IOException {
        if (parts.length < minimum) {
            throw parseError(sourceName, lineNumber, kind + " record has too few components");
        }
    }

    private static IOException parseError(String sourceName, int lineNumber, String message) {
        return new IOException("Invalid cosmetic OBJ " + sourceName + " at line " + lineNumber + ": " + message);
    }

    private static final class FaceVertex {
        private final int position;
        private final int uv;
        private final int normal;

        private FaceVertex(int position, int uv, int normal) {
            this.position = position;
            this.uv = uv;
            this.normal = normal;
        }
    }
}
