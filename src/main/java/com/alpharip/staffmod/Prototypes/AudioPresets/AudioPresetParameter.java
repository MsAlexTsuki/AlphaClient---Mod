package com.alpharip.staffmod.audiopresets;

/** One named numeric setting; meaning and supported range are defined by the eventual audio adapter. */
public final class AudioPresetParameter {
    private final String key;
    private final double value;
    public AudioPresetParameter(String key, double value) { this.key = key; this.value = value; }
    public String getKey() { return key; }
    public double getValue() { return value; }
}