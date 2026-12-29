package com.alpharip.staffmod.autotext;

public final class AutoTextSelection {
 private final String entryId;
 public AutoTextSelection(String id){if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("entryId");entryId=id.trim();}
 public String getEntryId(){return entryId;}
}