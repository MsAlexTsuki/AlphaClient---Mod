package com.alpharip.staffmod.Prototypes.Back;
/** Immutable search criteria for record text. */
public final class BackQuery {
 private final String text; private final int limit;
 public BackQuery(String text,int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);this.limit=limit;}
 public String getText(){return text;} public int getLimit(){return limit;}
}