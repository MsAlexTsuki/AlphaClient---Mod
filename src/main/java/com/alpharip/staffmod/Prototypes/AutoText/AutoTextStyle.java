package com.alpharip.staffmod.autotext;

public final class AutoTextStyle {
 private final String name;
 public AutoTextStyle(String n){if(n==null||n.trim().isEmpty())throw new IllegalArgumentException("name");name=n.trim();}
 public String getName(){return name;}
}