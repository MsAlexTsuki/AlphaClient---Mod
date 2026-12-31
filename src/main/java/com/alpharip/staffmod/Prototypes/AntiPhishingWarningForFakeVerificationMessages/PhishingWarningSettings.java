package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public final class PhishingWarningSettings {
    private boolean enabled = true;
    private PhishingSeverity minimumSeverity = PhishingSeverity.MEDIUM;

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public PhishingSeverity getMinimumSeverity() { return minimumSeverity; }

    public void setMinimumSeverity(PhishingSeverity minimumSeverity) {
        if (minimumSeverity == null || minimumSeverity == PhishingSeverity.NONE) {
            throw new IllegalArgumentException("minimumSeverity must be LOW or higher");
        }
        this.minimumSeverity = minimumSeverity;
    }
}
