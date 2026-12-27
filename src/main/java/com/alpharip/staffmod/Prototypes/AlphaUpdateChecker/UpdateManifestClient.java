package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.io.IOException;
import java.net.URL;
public final class UpdateManifestClient {
    private final ManifestTransport transport;
    private final UpdateManifestParser parser = new UpdateManifestParser();
    public UpdateManifestClient(ManifestTransport transport) {
        if (transport == null) throw new IllegalArgumentException("transport is required");
        this.transport = transport;
    }
    public UpdateManifest fetch(UpdateCheckRequest request) throws IOException {
        validateManifestUrl(request.getManifestUrl());
        String body = transport.fetch(request.getManifestUrl(), request.getConnectTimeoutMillis(),
                request.getReadTimeoutMillis(), request.getMaxManifestBytes());
        UpdateManifest manifest = parser.parse(body);
        if (manifest.getDownloadUrl() != null) validateHttpsUrl(manifest.getDownloadUrl());
        return manifest;
    }
    private static void validateManifestUrl(String value) throws IOException { validateHttpsUrl(value); }
    private static void validateHttpsUrl(String value) throws IOException {
        try {
            URL url = new URL(value);
            if (!"https".equalsIgnoreCase(url.getProtocol()) || url.getHost() == null || url.getHost().isEmpty())
                throw new IOException("Only absolute HTTPS URLs are accepted");
            if (url.getUserInfo() != null) throw new IOException("URLs containing user information are not accepted");
        } catch (IllegalArgumentException ex) { throw new IOException("Invalid URL", ex); }
    }
}
