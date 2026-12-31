package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdateManifest {
    private final Version latestVersion, minimumSupportedVersion;
    private final UpdateChannel channel;
    private final String downloadUrl, releaseNotes, publishedAt;
    public UpdateManifest(Version latestVersion, Version minimumSupportedVersion, UpdateChannel channel,
                          String downloadUrl, String releaseNotes, String publishedAt) {
        if (latestVersion == null || channel == null) throw new IllegalArgumentException("Version and channel are required");
        this.latestVersion = latestVersion; this.minimumSupportedVersion = minimumSupportedVersion;
        this.channel = channel; this.downloadUrl = downloadUrl; this.releaseNotes = releaseNotes; this.publishedAt = publishedAt;
    }
    public Version getLatestVersion() { return latestVersion; }
    public Version getMinimumSupportedVersion() { return minimumSupportedVersion; }
    public UpdateChannel getChannel() { return channel; }
    public String getDownloadUrl() { return downloadUrl; }
    public String getReleaseNotes() { return releaseNotes; }
    public String getPublishedAt() { return publishedAt; }
}
