package com.alpharip.staffmod.buttonhoversounds;

/** Immutable operation result with a concise diagnostic message. */
public final class ButtonHoverSoundResult {
    private final ButtonHoverSoundResultCode code;
    private final String message;

    public ButtonHoverSoundResult(ButtonHoverSoundResultCode code, String message) {
        if (code == null) {
            throw new IllegalArgumentException("Result code is required.");
        }
        this.code = code;
        this.message = message == null ? "" : message;
    }

    public ButtonHoverSoundResultCode getCode() { return code; }
    public String getMessage() { return message; }

    public boolean isPlayed() {
        return code == ButtonHoverSoundResultCode.PLAYED
                || code == ButtonHoverSoundResultCode.PREVIEW_PLAYED;
    }
}
