package com.alpharip.staffmod.chateventtimersexpansion;

/** Validation rules shared by the service and controller. */
public final class ChatEventTimersValidator {
    public boolean isValidName(String name, ChatEventTimersSettings settings) {
        return name != null && settings != null && !name.trim().isEmpty()
                && name.trim().length() <= settings.getMaximumNameLength();
    }

    public boolean isValidTimestamp(long timestamp) { return timestamp >= 0L; }
    public boolean isValidDuration(long durationMillis) { return durationMillis >= 0L; }

    public boolean isValidTimerInput(String name, long nowMillis, long durationMillis,
            ChatEventTimersSettings settings) {
        return isValidName(name, settings) && isValidTimestamp(nowMillis)
                && isValidDuration(durationMillis);
    }
}
