package com.alpharip.staffmod.autotext;

public final class AutoTextValidator {
 public String validateId(String v){return blank(v)?"Entry id is required.":null;}
 public String validateText(String v){return blank(v)?"Text content is required.":null;}
 public String validateLabel(String v,String field){return blank(v)?field+" is required.":null;}
 private boolean blank(String v){return v==null||v.trim().isEmpty();}
}