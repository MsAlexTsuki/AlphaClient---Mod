package com.alpharip.staffmod.blockplacementanalyzer;
public final class PlacementQuery {private final String text,type;public PlacementQuery(String t,String b){text=t==null?"":t.trim().toLowerCase(java.util.Locale.ROOT);type=b==null?"":b.trim().toLowerCase(java.util.Locale.ROOT);}public String getText(){return text;}public String getType(){return type;}}
