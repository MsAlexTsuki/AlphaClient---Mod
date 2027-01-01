package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdateCheckFormatter {
    public String format(UpdateCheckResult result) {
        if (result == null) return "Update status unavailable";
        if (result.getManifest() == null) return result.getStatus().name() + ": " + safe(result.getMessage());
        return result.getStatus().name() + ": " + result.getCurrentVersion() + " -> "
                + result.getManifest().getLatestVersion() + " (" + result.getManifest().getChannel().getId() + ")";
    }
    private static String safe(String value) { return value == null ? "" : value; }
}
