package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

public final class IntroValidator {
 private IntroValidator(){}
 public static long duration(long value){if(value<0L||value>30000L)throw new IllegalArgumentException("duration must be between 0 and 30000 ms");return value;}
 public static float progress(float value){if(Float.isNaN(value))return 0f;return Math.max(0f,Math.min(1f,value));}
}
