package com.alpharip.staffmod.Cosmetics.System;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;

import java.io.ByteArrayOutputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.util.zip.DeflaterOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Downloads the published cosmetic catalog and every asset referenced by it.
 * Network work is performed by the caller's background thread. Files are
 * written atomically into the Minecraft game directory and remain cached locally.
 */
public final class CosmeticExternalAssets {
    private static final String PUBLIC_BUCKET_URL =
            "https://lescvpixttmmbnaluidd.supabase.co/storage/v1/object/public/cosmetics/";
    private static final long MAX_CATALOG_BYTES = 2L * 1024L * 1024L;
    private static final long MAX_ASSET_BYTES = 50L * 1024L * 1024L;
    private static final long CACHE_MAX_AGE_MS = 24L * 60L * 60L * 1000L;

    private static volatile File cacheDirectory;
    private static volatile File catalogFile;
    private static volatile boolean ready;

    private CosmeticExternalAssets() {
    }

    public static boolean downloadCatalogAndAssets(Minecraft minecraft) {
        if (minecraft == null || minecraft.mcDataDir == null) return false;
        File root = new File(minecraft.mcDataDir, "alphaclient/cosmetics");
        if (!root.exists() && !root.mkdirs()) {
            System.err.println("[AlphaClient] Could not create external cosmetics cache: " + root);
            return false;
        }

        File downloadedCatalog = new File(root, "catalog.json");
        File marker = new File(root, ".catalog-cache");
        try {
            byte[] catalogBytes = download(PUBLIC_BUCKET_URL + "catalog.json", MAX_CATALOG_BYTES);
            String catalogHash = sha256(catalogBytes);
            JsonElement parsed = new JsonParser().parse(new String(catalogBytes, StandardCharsets.UTF_8));
            if (parsed == null || !parsed.isJsonObject()) {
                throw new IOException("Remote cosmetics catalog is not a JSON object.");
            }

            Set<String> objectPaths = collectAssetPaths(parsed.getAsJsonObject());
            boolean refresh = !downloadedCatalog.isFile() || !marker.isFile()
                    || !catalogHash.equals(readText(marker).split("\\n", 2)[0])
                    || System.currentTimeMillis() - marker.lastModified() > CACHE_MAX_AGE_MS;

            if (refresh) {
                for (String objectPath : objectPaths) {
                    if (objectPath.endsWith(".acape")) continue;
                    File destination = safeChild(root, objectPath);
                    byte[] asset = download(PUBLIC_BUCKET_URL + encodePath(objectPath), MAX_ASSET_BYTES);
                    writeAtomically(destination, asset);
                }
                for (String objectPath : objectPaths) {
                    if (objectPath.endsWith(".acape")) {
                        File generatedPack = safeChild(root, objectPath);
                        if (generatedPack.isFile() && !generatedPack.delete()) {
                            throw new IOException("Could not refresh generated cape pack: " + generatedPack);
                        }
                    }
                }
                generatePackedAnimations(parsed.getAsJsonObject(), root);
                writeAtomically(downloadedCatalog, catalogBytes);
                writeAtomically(marker, (catalogHash + "\n").getBytes(StandardCharsets.UTF_8));
            } else {
                for (String objectPath : objectPaths) {
                    if (objectPath.endsWith(".acape")) continue;
                    File destination = safeChild(root, objectPath);
                    if (!destination.isFile() || destination.length() == 0L) {
                        byte[] asset = download(PUBLIC_BUCKET_URL + encodePath(objectPath), MAX_ASSET_BYTES);
                        writeAtomically(destination, asset);
                    }
                }
                generatePackedAnimations(parsed.getAsJsonObject(), root);
            }

            cacheDirectory = root;
            catalogFile = downloadedCatalog;
            ready = true;
            System.out.println("[AlphaClient] External cosmetics cache ready: "
                    + objectPaths.size() + " referenced assets.");
            return true;
        } catch (Exception exception) {
            ready = false;
            System.err.println("[AlphaClient] External cosmetics download failed; bundled cosmetics remain active: "
                    + exception.getMessage());
            return false;
        }
    }

    public static boolean isReady() {
        return ready && catalogFile != null && catalogFile.isFile();
    }

    public static File getCatalogFile() {
        return isReady() ? catalogFile : null;
    }

    public static File getAssetFile(String resourceId) {
        File root = cacheDirectory;
        if (!isReady() || root == null || resourceId == null) return null;
        int separator = resourceId.indexOf(':');
        if (separator <= 0 || !resourceId.substring(0, separator).equals("alphastaffmod")) return null;
        String resourcePath = resourceId.substring(separator + 1);
        if (!resourcePath.startsWith("cosmetics/")) return null;
        String objectPath = resourcePath.substring("cosmetics/".length());
        try {
            File file = safeChild(root, objectPath);
            return file.isFile() ? file : null;
        } catch (IOException exception) {
            return null;
        }
    }

    private static Set<String> collectAssetPaths(JsonObject catalog) throws IOException {
        JsonElement entriesElement = catalog.get("cosmetics");
        if (entriesElement == null || !entriesElement.isJsonArray()) {
            throw new IOException("Remote cosmetics catalog has no cosmetics array.");
        }
        Set<String> paths = new LinkedHashSet<String>();
        JsonArray entries = entriesElement.getAsJsonArray();
        for (JsonElement entryElement : entries) {
            if (entryElement == null || !entryElement.isJsonObject()) continue;
            JsonObject entry = entryElement.getAsJsonObject();
            addResourcePath(paths, entry.get("model"));
            addResourcePath(paths, entry.get("texture"));
            JsonElement animationElement = entry.get("animation");
            if (animationElement == null || !animationElement.isJsonObject()) continue;
            JsonObject animation = animationElement.getAsJsonObject();
            JsonElement packElement = animation.get("pack");
            addResourcePath(paths, packElement);
            if (packElement != null && packElement.isJsonPrimitive()
                    && packElement.getAsJsonPrimitive().isString()) {
                String packResource = packElement.getAsString();
                int separator = packResource.indexOf(':');
                String packPath = separator >= 0 ? packResource.substring(separator + 1) : "";
                String packName = packPath.substring(packPath.lastIndexOf('/') + 1);
                if (packName.endsWith(".acape")) {
                    packName = packName.substring(0, packName.length() - 6);
                    int frameCount = animation.has("frameCount") ? animation.get("frameCount").getAsInt() : 0;
                    if (frameCount < 2 || frameCount > 256) {
                        throw new IOException("Invalid frame count for external cape pack: " + packResource);
                    }
                    for (int frame = 0; frame < frameCount; frame++) {
                        paths.add("textures/infinite_capes_pack/" + packName + "/frame_"
                                + String.format(java.util.Locale.ROOT, "%02d", frame) + ".png");
                    }
                }
            }
            JsonElement framesElement = animation.get("frames");
            if (framesElement != null && framesElement.isJsonArray()) {
                for (JsonElement frame : framesElement.getAsJsonArray()) addResourcePath(paths, frame);
            }
        }
        return paths;
    }

    private static void addResourcePath(Set<String> paths, JsonElement element) throws IOException {
        if (element == null || !element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) return;
        String value = element.getAsString().trim();
        int separator = value.indexOf(':');
        if (separator <= 0 || !value.substring(0, separator).equals("alphastaffmod")) {
            throw new IOException("Unsupported cosmetic resource namespace: " + value);
        }
        String path = value.substring(separator + 1);
        if (!path.startsWith("cosmetics/")) throw new IOException("Invalid cosmetic resource path: " + value);
        String objectPath = path.substring("cosmetics/".length());
        if (objectPath.isEmpty() || objectPath.startsWith("/") || objectPath.contains("../")
                || objectPath.equals("..") || objectPath.indexOf('\\') >= 0) {
            throw new IOException("Unsafe cosmetic resource path: " + value);
        }
        paths.add(objectPath);
    }

    /**
     * Rebuild generated .acape packs from the original PNG frames uploaded from
     * the repository. Gradle-generated pack files are not in the source upload.
     */
    private static void generatePackedAnimations(JsonObject catalog, File root) throws IOException {
        JsonArray entries = catalog.getAsJsonArray("cosmetics");
        for (JsonElement entryElement : entries) {
            if (!entryElement.isJsonObject()) continue;
            JsonObject entry = entryElement.getAsJsonObject();
            JsonElement animationElement = entry.get("animation");
            if (animationElement == null || !animationElement.isJsonObject()) continue;
            JsonObject animation = animationElement.getAsJsonObject();
            JsonElement packElement = animation.get("pack");
            if (packElement == null || !packElement.isJsonPrimitive()) continue;
            String packResource = packElement.getAsString();
            String fileName = packResource.substring(packResource.lastIndexOf('/') + 1);
            if (!fileName.endsWith(".acape")) continue;
            String packName = fileName.substring(0, fileName.length() - 6);
            int frameCount = animation.get("frameCount").getAsInt();
            File packFile = safeChild(root, "textures/animated_packs/" + fileName);
            if (packFile.isFile() && packFile.length() > 0L) continue;

            File frameDirectory = safeChild(root, "textures/infinite_capes_pack/" + packName);
            File firstFrameFile = new File(frameDirectory, "frame_00.png");
            BufferedImage firstFrame = ImageIO.read(firstFrameFile);
            if (firstFrame == null || firstFrame.getWidth() != 512 || firstFrame.getHeight() != 256) {
                throw new IOException("Invalid first frame for external cape pack: " + firstFrameFile);
            }
            int width = firstFrame.getWidth();
            int height = firstFrame.getHeight();
            int pixelCount = width * height;
            File parent = packFile.getParentFile();
            if (!parent.exists() && !parent.mkdirs()) throw new IOException("Could not create " + parent);
            File temporary = new File(parent, packFile.getName() + ".download");
            try (BufferedOutputStream raw = new BufferedOutputStream(new FileOutputStream(temporary))) {
                DataOutputStream header = new DataOutputStream(raw);
                header.writeInt(0x41434150);
                header.writeInt(1);
                header.writeInt(width);
                header.writeInt(height);
                header.writeInt(frameCount);
                header.flush();

                DeflaterOutputStream compressed = new DeflaterOutputStream(raw);
                DataOutputStream packed = new DataOutputStream(compressed);
                int[] previousPixels = null;
                for (int frameIndex = 0; frameIndex < frameCount; frameIndex++) {
                    File frameFile = new File(frameDirectory,
                            "frame_" + String.format(java.util.Locale.ROOT, "%02d", frameIndex) + ".png");
                    BufferedImage frame = ImageIO.read(frameFile);
                    if (frame == null || frame.getWidth() != width || frame.getHeight() != height) {
                        throw new IOException("Cape frame dimensions do not match: " + frameFile);
                    }
                    int[] pixels = frame.getRGB(0, 0, width, height, null, 0, width);
                    for (int pixel = 0; pixel < pixelCount; pixel++) {
                        int value = previousPixels == null ? pixels[pixel] : pixels[pixel] ^ previousPixels[pixel];
                        packed.writeInt(value);
                    }
                    previousPixels = pixels;
                }
                packed.close();
            }
            if (packFile.exists() && !packFile.delete()) throw new IOException("Could not replace " + packFile);
            if (!temporary.renameTo(packFile)) throw new IOException("Could not finalize " + packFile);
        }
    }

    private static byte[] download(String address, long maximumBytes) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) new URL(address).openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(30000);
        connection.setUseCaches(false);
        try {
            int status = connection.getResponseCode();
            if (status != HttpURLConnection.HTTP_OK) {
                throw new IOException("HTTP " + status + " while downloading " + address);
            }
            long declaredLength = connection.getContentLengthLong();
            if (declaredLength > maximumBytes) throw new IOException("Cosmetic asset exceeds size limit: " + address);
            try (InputStream input = connection.getInputStream();
                 ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[16384];
                int read;
                long total = 0L;
                while ((read = input.read(buffer)) != -1) {
                    total += read;
                    if (total > maximumBytes) throw new IOException("Cosmetic asset exceeds size limit: " + address);
                    output.write(buffer, 0, read);
                }
                return output.toByteArray();
            }
        } finally {
            connection.disconnect();
        }
    }

    private static File safeChild(File root, String relativePath) throws IOException {
        File child = new File(root, relativePath.replace('/', File.separatorChar));
        String rootPath = root.getCanonicalPath() + File.separator;
        if (!child.getCanonicalPath().startsWith(rootPath)) {
            throw new IOException("Cosmetic path escapes cache directory: " + relativePath);
        }
        return child;
    }

    private static String encodePath(String path) throws IOException {
        String[] parts = path.split("/");
        StringBuilder encoded = new StringBuilder();
        for (String part : parts) {
            if (encoded.length() > 0) encoded.append('/');
            encoded.append(java.net.URLEncoder.encode(part, "UTF-8").replace("+", "%20"));
        }
        return encoded.toString();
    }

    private static String sha256(byte[] bytes) throws Exception {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
        StringBuilder value = new StringBuilder();
        for (byte item : digest) value.append(String.format("%02x", item & 255));
        return value.toString();
    }

    private static String readText(File file) throws IOException {
        byte[] bytes = downloadFileBytes(file);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    private static byte[] downloadFileBytes(File file) throws IOException {
        try (InputStream input = new java.io.FileInputStream(file);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[1024];
            int read;
            while ((read = input.read(buffer)) != -1) output.write(buffer, 0, read);
            return output.toByteArray();
        }
    }

    private static void writeAtomically(File destination, byte[] bytes) throws IOException {
        File parent = destination.getParentFile();
        if (!parent.exists() && !parent.mkdirs()) throw new IOException("Could not create " + parent);
        File temporary = new File(parent, destination.getName() + ".download");
        try (FileOutputStream output = new FileOutputStream(temporary)) {
            output.write(bytes);
            output.getFD().sync();
        }
        if (destination.exists() && !destination.delete()) {
            temporary.delete();
            throw new IOException("Could not replace cached cosmetic file: " + destination);
        }
        if (!temporary.renameTo(destination)) {
            temporary.delete();
            throw new IOException("Could not finalize cached cosmetic file: " + destination);
        }
    }
}
