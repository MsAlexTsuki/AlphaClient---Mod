package com.alpharip.staffmod.clickburstanalyzer;

/** Optional case-insensitive session ID substring filter. */
public final class ClickBurstQuery { private final String text; public ClickBurstQuery(String text){this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);} public String getText(){return text;} }
