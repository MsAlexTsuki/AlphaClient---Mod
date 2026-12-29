package com.alpharip.staffmod.audiopresets;

public final class AudioPresetResult {
    private final AudioPresetResultCode code;
    private final String message;
    private AudioPresetResult(AudioPresetResultCode code, String message) { this.code = code; this.message = message; }
    public static AudioPresetResult success(String message) { return new AudioPresetResult(AudioPresetResultCode.SUCCESS, message); }
    public static AudioPresetResult failure(AudioPresetResultCode code, String message) { return new AudioPresetResult(code, message); }
    public boolean isSuccessful() { return code == AudioPresetResultCode.SUCCESS; }
    public AudioPresetResultCode getCode() { return code; }
    public String getMessage() { return message; }
}