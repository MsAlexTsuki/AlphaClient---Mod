package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdateCheckConfiguration {
    private final String stableManifestUrl, betaManifestUrl;
    private final int connectTimeoutMillis, readTimeoutMillis, maxManifestBytes;
    public UpdateCheckConfiguration(String stableManifestUrl, String betaManifestUrl,
                                    int connectTimeoutMillis, int readTimeoutMillis, int maxManifestBytes) {
        if (connectTimeoutMillis < 1 || readTimeoutMillis < 1 || maxManifestBytes < 128)
            throw new IllegalArgumentException("Invalid request limits");
        this.stableManifestUrl = stableManifestUrl; this.betaManifestUrl = betaManifestUrl;
        this.connectTimeoutMillis = connectTimeoutMillis; this.readTimeoutMillis = readTimeoutMillis;
        this.maxManifestBytes = maxManifestBytes;
    }
    public String getManifestUrl(UpdateChannel channel) {
        return channel == UpdateChannel.STABLE ? stableManifestUrl : betaManifestUrl;
    }
    public int getConnectTimeoutMillis() { return connectTimeoutMillis; }
    public int getReadTimeoutMillis() { return readTimeoutMillis; }
    public int getMaxManifestBytes() { return maxManifestBytes; }
}
