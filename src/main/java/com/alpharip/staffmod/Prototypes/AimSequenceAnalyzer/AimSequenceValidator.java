package com.alpharip.staffmod.aimsequenceanalyzer;
/** Validates finite values and non-negative timestamps. */
public final class AimSequenceValidator {
 private AimSequenceValidator(){}
 public static String validate(double value,long timestamp){if(Double.isNaN(value)||Double.isInfinite(value))return "Value must be finite";if(timestamp<0)return "Timestamp must not be negative";return null;}
}