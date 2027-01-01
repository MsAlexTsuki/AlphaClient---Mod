package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

public final class FeatureFlagValidator {
    private FeatureFlagValidator(){}
    public static String requireKey(String value){String v=requireText(value,"key");if(!v.matches("[a-zA-Z0-9][a-zA-Z0-9._-]{0,95}"))throw new IllegalArgumentException("invalid flag key");return v;}
    public static String requireText(String value,String field){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(field+" is required");return value.trim();}
}
