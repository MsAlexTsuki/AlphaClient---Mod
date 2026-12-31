package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdateCheckRequest {
    private final String currentVersion, manifestUrl;
    private final UpdateChannel channel;
    private final int connectTimeoutMillis, readTimeoutMillis, maxManifestBytes;
    public UpdateCheckRequest(String currentVersion, String manifestUrl, UpdateChannel channel,
                              int connectTimeoutMillis, int readTimeoutMillis, int maxManifestBytes) {
        if (currentVersion == null || manifestUrl == null || channel == null) throw new IllegalArgumentException("Version, URL and channel are required");
        if (connectTimeoutMillis < 1 || readTimeoutMillis < 1 || maxManifestBytes < 128)
            throw new IllegalArgumentException("Invalid timeout or manifest size limit");
        this.currentVersion = currentVersion; this.manifestUrl = manifestUrl; this.channel = channel;
        this.connectTimeoutMillis = connectTimeoutMillis; this.readTimeoutMillis = readTimeoutMillis;
        this.maxManifestBytes = maxManifestBytes;
    }
    public String getCurrentVersion() { return currentVersion; }
    public String getManifestUrl() { return manifestUrl; }
    public UpdateChannel getChannel() { return channel; }
    public int getConnectTimeoutMillis() { return connectTimeoutMillis; }
    public int getReadTimeoutMillis() { return readTimeoutMillis; }
    public int getMaxManifestBytes() { return maxManifestBytes; }
}
