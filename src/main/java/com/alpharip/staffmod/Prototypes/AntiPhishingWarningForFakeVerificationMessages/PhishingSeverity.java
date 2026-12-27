package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

public enum PhishingSeverity {
    NONE, LOW, MEDIUM, HIGH, CRITICAL;

    public boolean meets(PhishingSeverity minimum) {
        return minimum != null && ordinal() >= minimum.ordinal();
    }
}
