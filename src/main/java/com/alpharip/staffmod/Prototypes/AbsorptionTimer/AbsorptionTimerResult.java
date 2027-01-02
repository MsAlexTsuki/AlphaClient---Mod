package com.alpharip.staffmod.absorptiontimer;

public final class AbsorptionTimerResult {
    private final AbsorptionTimerResultCode code;
    private final String effectId;
    private final String message;

    public AbsorptionTimerResult(AbsorptionTimerResultCode code, String effectId,
            String message) {
        this.code = code;
        this.effectId = effectId;
        this.message = message;
    }

    public AbsorptionTimerResultCode getCode() { return code; }
    public String getEffectId() { return effectId; }
    public String getMessage() { return message; }
    public boolean isSuccessful() {
        return code == AbsorptionTimerResultCode.STARTED
            || code == AbsorptionTimerResultCode.UPDATED
            || code == AbsorptionTimerResultCode.REMOVED
            || code == AbsorptionTimerResultCode.PAUSED
            || code == AbsorptionTimerResultCode.RESUMED
            || code == AbsorptionTimerResultCode.CLEARED;
    }
}