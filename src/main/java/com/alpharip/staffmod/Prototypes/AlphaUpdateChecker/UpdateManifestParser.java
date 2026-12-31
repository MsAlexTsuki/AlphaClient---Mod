package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.Reader;
import java.util.Properties;

/** Parses a small UTF-8 Java-properties manifest; no third-party JSON library is assumed. */
public final class UpdateManifestParser {
    public UpdateManifest parse(String content) throws IOException {
        if (content == null || content.trim().isEmpty()) throw new IOException("Manifest is empty");
        Properties properties = new Properties();
        properties.load(new StringReader(content));
        try {
            Version latest = Version.parse(required(properties, "latestVersion"));
            String min = properties.getProperty("minimumSupportedVersion");
            Version minimum = min == null || min.trim().isEmpty() ? null : Version.parse(min.trim());
            UpdateChannel channel = UpdateChannel.fromId(required(properties, "channel"));
            String download = trimToNull(properties.getProperty("downloadUrl"));
            String notes = trimToNull(properties.getProperty("releaseNotes"));
            String published = trimToNull(properties.getProperty("publishedAt"));
            return new UpdateManifest(latest, minimum, channel, download, notes, published);
        } catch (IllegalArgumentException ex) {
            throw new IOException("Manifest contains invalid fields: " + ex.getMessage(), ex);
        }
    }
    private static String required(Properties p, String key) throws IOException {
        String value = trimToNull(p.getProperty(key));
        if (value == null) throw new IOException("Missing manifest field: " + key);
        return value;
    }
    private static String trimToNull(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        return value.trim();
    }
}
