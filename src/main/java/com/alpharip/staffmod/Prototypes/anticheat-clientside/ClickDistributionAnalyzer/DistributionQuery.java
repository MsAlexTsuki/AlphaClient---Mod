package com.alpharip.staffmod.clickdistributionanalyzer;

/** Optional case-insensitive dataset ID substring. */
public final class DistributionQuery {private final String text;public DistributionQuery(String t){text=t==null?"":t.trim().toLowerCase(java.util.Locale.ROOT);}public String getText(){return text;}}
