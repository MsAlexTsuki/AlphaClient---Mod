package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

/** HTTPS-only bounded manifest transport. Redirects are disabled to avoid protocol downgrade. */
public final class UrlConnectionManifestTransport implements ManifestTransport {
    public String fetch(String manifestUrl, int connectTimeoutMillis, int readTimeoutMillis, int maxBytes) throws IOException {
        URL url = new URL(manifestUrl);
        if (!"https".equalsIgnoreCase(url.getProtocol())) throw new IOException("Update manifest URL must use HTTPS");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(connectTimeoutMillis);
        connection.setReadTimeout(readTimeoutMillis);
        connection.setInstanceFollowRedirects(false);
        connection.setRequestProperty("Accept", "text/plain");
        connection.setRequestProperty("User-Agent", "AlphaClient-UpdateChecker-Prototype");
        try {
            int status = connection.getResponseCode();
            if (status != HttpURLConnection.HTTP_OK) throw new IOException("Manifest server returned HTTP " + status);
            InputStream input = connection.getInputStream();
            try {
                ByteArrayOutputStream output = new ByteArrayOutputStream();
                byte[] buffer = new byte[2048];
                int read, total = 0;
                while ((read = input.read(buffer)) != -1) {
                    total += read;
                    if (total > maxBytes) throw new IOException("Manifest exceeds configured size limit");
                    output.write(buffer, 0, read);
                }
                return new String(output.toByteArray(), Charset.forName("UTF-8"));
            } finally { input.close(); }
        } finally { connection.disconnect(); }
    }
}
