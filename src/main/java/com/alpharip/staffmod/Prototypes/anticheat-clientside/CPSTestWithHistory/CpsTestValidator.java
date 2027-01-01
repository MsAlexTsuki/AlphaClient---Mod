package com.alpharip.staffmod.cpstestwithhistory;

/** Validates test timing and click-count constraints. */
public final class CpsTestValidator {
    public CpsTestValidation validateSettings(CpsTestSettings settings) {
        if (settings == null) {
            return invalid(CpsTestResultCode.INVALID_SETTINGS,
                "Test settings must not be null.");
        }
        return valid("Test settings are valid.");
    }

    public CpsTestValidation validateResult(long durationMillis, int clicks,
                                            CpsTestSettings settings) {
        CpsTestValidation settingsCheck = validateSettings(settings);
        if (!settingsCheck.isValid()) {
            return settingsCheck;
        }
        if (durationMillis <= 0L) {
            return invalid(CpsTestResultCode.INVALID_DURATION,
                "Test duration must be greater than zero.");
        }
        if (durationMillis > settings.getMaximumDurationMillis()) {
            return invalid(CpsTestResultCode.TEST_TOO_LONG,
                "Test duration exceeded the configured maximum.");
        }
        if (clicks < 0 || clicks > settings.getMaximumClicks()) {
            return invalid(CpsTestResultCode.CLICK_LIMIT_REACHED,
                "Click count is outside the configured range.");
        }
        return valid("Test result is valid.");
    }

    private CpsTestValidation valid(String message) {
        return new CpsTestValidation(true, CpsTestResultCode.SUCCESS, message);
    }

    private CpsTestValidation invalid(CpsTestResultCode code, String message) {
        return new CpsTestValidation(false, code, message);
    }
}
