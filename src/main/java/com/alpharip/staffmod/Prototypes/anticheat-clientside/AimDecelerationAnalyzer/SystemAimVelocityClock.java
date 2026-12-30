package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
/** System-clock implementation for local prototype use. */
public final class SystemAimVelocityClock implements AimVelocityClock {
 @Override public long currentTimeMillis(){return System.currentTimeMillis();}
}