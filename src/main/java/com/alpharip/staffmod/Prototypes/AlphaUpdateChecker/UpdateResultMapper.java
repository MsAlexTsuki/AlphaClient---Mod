package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdateResultMapper {
    public UpdateAvailability map(UpdateCheckResult result) {
        if (result == null) return UpdateAvailability.CHECK_FAILED;
        switch (result.getStatus()) {
            case UPDATE_AVAILABLE: return UpdateAvailability.AVAILABLE;
            case UPDATE_REQUIRED: return UpdateAvailability.REQUIRED;
            case UP_TO_DATE: return UpdateAvailability.CURRENT;
            case DISABLED: return UpdateAvailability.CHECK_DISABLED;
            default: return UpdateAvailability.CHECK_FAILED;
        }
    }
}
