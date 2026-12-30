package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
/** System-clock implementation for local prototype use. */
public final class SystemAimChangeClock implements AimChangeClock {
 @Override public long currentTimeMillis(){return System.currentTimeMillis();}
}