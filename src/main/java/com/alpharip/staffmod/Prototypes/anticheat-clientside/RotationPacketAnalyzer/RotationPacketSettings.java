package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationPacketAnalyzer;
/** Analysis bound only; no angle range or cheat threshold is assumed. */
public final class RotationPacketSettings {private final int maximumSamples;public RotationPacketSettings(int maximumSamples){this.maximumSamples=maximumSamples;}public int getMaximumSamples(){return maximumSamples;}}