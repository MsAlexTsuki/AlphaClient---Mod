package com.alpharip.staffmod.autotext;

public final class AutoTextCategory {
 private final String name;
 public AutoTextCategory(String n){if(n==null||n.trim().isEmpty())throw new IllegalArgumentException("name");name=n.trim();}
 public String getName(){return name;}
}