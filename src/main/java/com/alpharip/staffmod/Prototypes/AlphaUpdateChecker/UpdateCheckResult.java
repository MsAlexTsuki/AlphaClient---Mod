package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdateCheckResult {
    private final UpdateCheckStatus status;
    private final String currentVersion, message;
    private final UpdateManifest manifest;
    private UpdateCheckResult(UpdateCheckStatus status, String currentVersion, UpdateManifest manifest, String message) {
        this.status = status; this.currentVersion = currentVersion; this.manifest = manifest; this.message = message;
    }
    public static UpdateCheckResult of(UpdateCheckStatus s, String current, UpdateManifest m, String message) {
        return new UpdateCheckResult(s, current, m, message);
    }
    public static UpdateCheckResult disabled() { return of(UpdateCheckStatus.DISABLED, null, null, "Update checking is disabled"); }
    public UpdateCheckStatus getStatus() { return status; }
    public String getCurrentVersion() { return currentVersion; }
    public UpdateManifest getManifest() { return manifest; }
    public String getMessage() { return message; }
    public String toRecord() {
        return status.name() + (manifest == null ? "" : " latest=" + manifest.getLatestVersion())
                + (message == null ? "" : " message=" + message);
    }
}
