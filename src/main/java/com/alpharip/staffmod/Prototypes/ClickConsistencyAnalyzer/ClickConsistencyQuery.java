package com.alpharip.staffmod.clickconsistencianalyzer;

/** Optional case-insensitive session identifier substring. */
public final class ClickConsistencyQuery {private final String text;public ClickConsistencyQuery(String text){this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);}public String getText(){return text;}}
