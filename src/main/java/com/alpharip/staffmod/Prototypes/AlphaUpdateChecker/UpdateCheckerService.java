package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.io.IOException;
public final class UpdateCheckerService {
    private final UpdateManifestClient client;
    public UpdateCheckerService(UpdateManifestClient client) {
        if (client == null) throw new IllegalArgumentException("client is required");
        this.client = client;
    }
    public UpdateCheckResult check(UpdateCheckRequest request) {
        if (request == null) return UpdateCheckResult.of(UpdateCheckStatus.INVALID_REQUEST, null, null, "Request is missing");
        Version current;
        try { current = Version.parse(request.getCurrentVersion()); }
        catch (IllegalArgumentException ex) { return UpdateCheckResult.of(UpdateCheckStatus.INVALID_REQUEST, request.getCurrentVersion(), null, ex.getMessage()); }
        try {
            UpdateManifest manifest = client.fetch(request);
            if (manifest.getChannel() != request.getChannel())
                return UpdateCheckResult.of(UpdateCheckStatus.INVALID_MANIFEST, current.toString(), manifest, "Manifest channel does not match requested channel");
            if (manifest.getMinimumSupportedVersion() != null
                    && current.compareTo(manifest.getMinimumSupportedVersion()) < 0)
                return UpdateCheckResult.of(UpdateCheckStatus.UPDATE_REQUIRED, current.toString(), manifest, "Current version is below the minimum supported version");
            if (manifest.getLatestVersion().compareTo(current) > 0)
                return UpdateCheckResult.of(UpdateCheckStatus.UPDATE_AVAILABLE, current.toString(), manifest, "A newer version is available");
            return UpdateCheckResult.of(UpdateCheckStatus.UP_TO_DATE, current.toString(), manifest, "No newer version is available");
        } catch (IOException | IllegalArgumentException ex) {
            return UpdateCheckResult.of(UpdateCheckStatus.NETWORK_ERROR, current.toString(), null, ex.getMessage());
        }
    }
}
