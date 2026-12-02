package com.alpharip.staffmod.Cosmetics.System;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;

import java.io.ByteArrayOutputStream;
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
 * Downloads the published cosmetic catalog and only the assets owned by the
 * active Alpha account. Network work runs on a background thread, and files
 * are written atomically into account-scoped local cache directories.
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

            // Catalog metadata is cached separately; cosmetic binaries are downloaded
            // only after the signed-in account's ownership has been verified.
            writeAtomically(downloadedCatalog, catalogBytes);
            cacheDirectory = root;
            catalogFile = downloadedCatalog;
            ready = true;
            System.out.println("[AlphaClient] External cosmetics catalog metadata is ready.");
            return true;
        } catch (Exception exception) {
            ready = false;
            System.err.println("[AlphaClient] External cosmetics catalog download failed; cosmetic assets remain unavailable: "
                    + exception.getMessage());
            return false;
        }
    }

    /** Downloads only assets owned by the currently authenticated Alpha account. */
    public static synchronized boolean downloadOwnedAssets(Minecraft minecraft, String accountId,
                                                             Set<String> ownedCosmeticIds) {
        if (!isReady() || minecraft == null || minecraft.mcDataDir == null
                || accountId == null || accountId.trim().isEmpty() || ownedCosmeticIds == null) return false;
        String accountKey = accountId.replaceAll("[^a-zA-Z0-9_-]", "_");
        File accountRoot = new File(minecraft.mcDataDir, "alphaclient/cosmetics/accounts/" + accountKey);
        if (!accountRoot.exists() && !accountRoot.mkdirs()) return false;
        try {
            JsonElement parsed = new JsonParser().parse(readText(catalogFile));
            if (parsed == null || !parsed.isJsonObject()) throw new IOException("Invalid cosmetics catalog.");
            JsonArray entries = parsed.getAsJsonObject().getAsJsonArray("cosmetics");
            Set<String> owned = new LinkedHashSet<String>();
            for (String id : ownedCosmeticIds) if (id != null) owned.add(id.trim().toLowerCase(java.util.Locale.ROOT));
            Set<String> paths = new LinkedHashSet<String>();
            JsonArray ownedEntries = new JsonArray();
            for (JsonElement element : entries) {
                if (!element.isJsonObject()) continue;
                JsonObject item = element.getAsJsonObject();
                JsonElement idElement = item.get("id");
                if (idElement == null || !owned.contains(idElement.getAsString().trim().toLowerCase(java.util.Locale.ROOT))) continue;
                ownedEntries.add(item);
                addResourcePath(paths, item.get("model"));
                addResourcePath(paths, item.get("texture"));
                JsonElement animationElement = item.get("animation");
                if (animationElement != null && animationElement.isJsonObject()) {
                    JsonObject animation = animationElement.getAsJsonObject();
                    JsonElement frames = animation.get("frames");
                    if (frames != null && frames.isJsonArray())
                        for (JsonElement frame : frames.getAsJsonArray()) addResourcePath(paths, frame);
                }
            }
            // Remove stale files from this account's cache if ownership was revoked.
            purgeUnownedFiles(accountRoot, accountRoot, paths);
            for (String objectPath : paths) {
                File destination = safeChild(accountRoot, objectPath);
                if (!destination.isFile() || destination.length() == 0L) {
                    byte[] bytes = download(PUBLIC_BUCKET_URL + encodePath(objectPath), MAX_ASSET_BYTES);
                    writeAtomically(destination, bytes);
                }
            }
            cacheDirectory = accountRoot;
            return true;
        } catch (Exception exception) {
            System.err.println("[AlphaClient] Could not download owned cosmetic assets: " + exception.getMessage());
            return false;
        }
    }

    private static void purgeUnownedFiles(File root, File current, Set<String> ownedPaths) {
        File[] children = current.listFiles();
        if (children == null) return;
        for (File child : children) {
            if (child.isDirectory()) {
                purgeUnownedFiles(root, child, ownedPaths);
                File[] remaining = child.listFiles();
                if (remaining != null && remaining.length == 0) child.delete();
            } else {
                String relative = root.toURI().relativize(child.toURI()).getPath();
                if (!ownedPaths.contains(relative)) child.delete();
            }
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
