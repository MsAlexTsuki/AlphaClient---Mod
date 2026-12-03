package com.alpharip.staffmod.Cosmetics.System;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;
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
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Downloads the public cosmetic catalog and the shared assets needed to preview
 * and render every published cape. Cosmetic ownership is intentionally not used
 * to decide which public assets are available on this client.
 */
public final class CosmeticExternalAssets {
    private static final String PUBLIC_BUCKET_URL =
            "https://lescvpixttmmbnaluidd.supabase.co/storage/v1/object/public/cosmetics/";
    private static final long MAX_CATALOG_BYTES = 2L * 1024L * 1024L;
    private static final long MAX_ASSET_BYTES = 50L * 1024L * 1024L;

    private static volatile File cacheDirectory;
    private static volatile File accountCacheDirectory;
    private static volatile String accountCacheAccountId;
    private static volatile File catalogFile;
    private static volatile boolean ready;

    private CosmeticExternalAssets() {
    }

    public static synchronized boolean downloadCatalogAndAssets(Minecraft minecraft) {
        if (minecraft == null || minecraft.mcDataDir == null) return false;
        File root = new File(minecraft.mcDataDir, "alphaclient/cosmetics");
        File sharedAssets = new File(root, "shared");
        if ((!root.exists() && !root.mkdirs())
                || (!sharedAssets.exists() && !sharedAssets.mkdirs())) {
            System.err.println("[AlphaClient] Could not create the shared cosmetics cache: " + root);
            return false;
        }

        File downloadedCatalog = new File(root, "catalog.json");
        try {
            byte[] catalogBytes = download(PUBLIC_BUCKET_URL + "catalog.json", MAX_CATALOG_BYTES);
            JsonElement parsed = new JsonParser().parse(new String(catalogBytes, StandardCharsets.UTF_8));
            if (parsed == null || !parsed.isJsonObject()) {
                throw new IOException("Remote cosmetics catalog is not a JSON object.");
            }

            JsonElement cosmeticsElement = parsed.getAsJsonObject().get("cosmetics");
            if (cosmeticsElement == null || !cosmeticsElement.isJsonArray()) {
                throw new IOException("Remote cosmetics catalog has no cosmetics array.");
            }

            Set<String> capeAssetPaths = new LinkedHashSet<String>();
            JsonArray cosmetics = cosmeticsElement.getAsJsonArray();
            for (JsonElement element : cosmetics) {
                if (element == null || !element.isJsonObject()) continue;
                JsonObject item = element.getAsJsonObject();
                JsonElement type = item.get("type");
                if (type == null || !type.isJsonPrimitive()
                        || !"CAPE".equalsIgnoreCase(type.getAsString().trim())) continue;

                addResourcePath(capeAssetPaths, item.get("model"));
                addResourcePath(capeAssetPaths, item.get("texture"));
                JsonElement animationElement = item.get("animation");
                if (animationElement != null && animationElement.isJsonObject()) {
                    JsonElement frames = animationElement.getAsJsonObject().get("frames");
                    if (frames != null && frames.isJsonArray()) {
                        for (JsonElement frame : frames.getAsJsonArray()) {
                            addResourcePath(capeAssetPaths, frame);
                        }
                    }
                }
            }

            writeAtomically(downloadedCatalog, catalogBytes);
            for (String objectPath : capeAssetPaths) {
                File destination = safeChild(sharedAssets, objectPath);
                if (!destination.isFile() || destination.length() == 0L) {
                    byte[] bytes = download(PUBLIC_BUCKET_URL + encodePath(objectPath), MAX_ASSET_BYTES);
                    writeAtomically(destination, bytes);
                }
            }

            cacheDirectory = sharedAssets;
            catalogFile = downloadedCatalog;
            ready = true;
            System.out.println("[AlphaClient] Public cape catalog and " + capeAssetPaths.size()
                    + " shared cape assets are ready.");
            return true;
        } catch (Exception exception) {
            ready = false;
            System.err.println("[AlphaClient] Public cape assets could not be prepared: "
                    + exception.getMessage());
            return false;
        }
    }

    /** Downloads non-cape assets only for cosmetics owned by the active Alpha account. */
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
            for (String id : ownedCosmeticIds) {
                if (id != null) owned.add(id.trim().toLowerCase(java.util.Locale.ROOT));
            }

            Set<String> paths = new LinkedHashSet<String>();
            for (JsonElement element : entries) {
                if (element == null || !element.isJsonObject()) continue;
                JsonObject item = element.getAsJsonObject();
                JsonElement type = item.get("type");
                if (type != null && type.isJsonPrimitive()
                        && "CAPE".equalsIgnoreCase(type.getAsString().trim())) continue;
                JsonElement idElement = item.get("id");
                if (idElement == null || !owned.contains(
                        idElement.getAsString().trim().toLowerCase(java.util.Locale.ROOT))) continue;

                addResourcePath(paths, item.get("model"));
                addResourcePath(paths, item.get("texture"));
                JsonElement animationElement = item.get("animation");
                if (animationElement != null && animationElement.isJsonObject()) {
                    JsonElement frames = animationElement.getAsJsonObject().get("frames");
                    if (frames != null && frames.isJsonArray()) {
                        for (JsonElement frame : frames.getAsJsonArray()) addResourcePath(paths, frame);
                    }
                }
            }

            purgeUnownedFiles(accountRoot, accountRoot, paths);
            for (String objectPath : paths) {
                File destination = safeChild(accountRoot, objectPath);
                if (!destination.isFile() || destination.length() == 0L) {
                    byte[] bytes = download(PUBLIC_BUCKET_URL + encodePath(objectPath), MAX_ASSET_BYTES);
                    writeAtomically(destination, bytes);
                }
            }
            accountCacheDirectory = accountRoot;
            accountCacheAccountId = accountId;
            return true;
        } catch (Exception exception) {
            System.err.println("[AlphaClient] Could not download owned non-cape cosmetic assets: "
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
            File sharedFile = safeChild(root, objectPath);
            if (sharedFile.isFile() && sharedFile.length() > 0L) return sharedFile;
            File accountRoot = accountCacheDirectory;
            String activeAccountId = SupabaseCommunityService.getSignedInUserId();
            if (accountRoot == null || accountCacheAccountId == null
                    || !accountCacheAccountId.equals(activeAccountId)) return null;
            File ownedFile = safeChild(accountRoot, objectPath);
            return ownedFile.isFile() && ownedFile.length() > 0L ? ownedFile : null;
        } catch (IOException exception) {
            return null;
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

    private static String readText(File file) throws IOException {
        try (InputStream input = new java.io.FileInputStream(file);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[1024];
            int read;
            while ((read = input.read(buffer)) != -1) output.write(buffer, 0, read);
            return new String(output.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private static void addResourcePath(Set<String> paths, JsonElement element) throws IOException {
        if (element == null || !element.isJsonPrimitive()
                || !element.getAsJsonPrimitive().isString()) return;
        String value = element.getAsString().trim();
        int separator = value.indexOf(':');
        if (separator <= 0 || !value.substring(0, separator).equals("alphastaffmod")) {
            throw new IOException("Unsupported cosmetic resource namespace: " + value);
        }
        String path = value.substring(separator + 1);
        if (!path.startsWith("cosmetics/")) {
            throw new IOException("Invalid cosmetic resource path: " + value);
        }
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
            if (declaredLength > maximumBytes) {
                throw new IOException("Cosmetic asset exceeds size limit: " + address);
            }
            try (InputStream input = connection.getInputStream();
                 ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[16384];
                int read;
                long total = 0L;
                while ((read = input.read(buffer)) != -1) {
                    total += read;
                    if (total > maximumBytes) {
                        throw new IOException("Cosmetic asset exceeds size limit: " + address);
                    }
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

    private static void writeAtomically(File destination, byte[] bytes) throws IOException {
        File parent = destination.getParentFile();
        if (!parent.exists() && !parent.mkdirs()) {
            throw new IOException("Could not create " + parent);
        }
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
