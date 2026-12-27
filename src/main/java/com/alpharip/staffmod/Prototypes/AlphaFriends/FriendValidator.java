package com.alpharip.staffmod.Prototypes.AlphaFriends;

public final class FriendValidator {
 private FriendValidator(){}
 public static String requireId(String value){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException("player id is required");return value.trim();}
 public static String requireName(String value){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException("username is required");return value.trim();}
}
