package com.alpharip.staffmod.armortinting;
public final class ArmorColorParser {
 public ArmorColor parse(String value){if(value==null)throw new IllegalArgumentException("Color is required.");String h=value.trim();if(h.startsWith("#"))h=h.substring(1);if(h.length()!=6)throw new IllegalArgumentException("Expected six hexadecimal digits.");try{int n=Integer.parseInt(h,16);return new ArmorColor((n>>16)&255,(n>>8)&255,n&255);}catch(NumberFormatException e){throw new IllegalArgumentException("Invalid hexadecimal color.",e);}}
}