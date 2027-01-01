package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

public final class MediaValidator {
 private MediaValidator(){}
 public static String required(String value,String field){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(field+" is required");return value.trim();}
 public static String optional(String value){return value==null?"":value.trim();}
 public static void timestamp(long value){if(value<0)throw new IllegalArgumentException("timestamp cannot be negative");}
}
