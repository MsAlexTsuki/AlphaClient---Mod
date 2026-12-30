package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.Locale;
/** Optional normalized session-ID substring query. */
public final class RhythmQuery {private final String idContains;public RhythmQuery(String v){idContains=v==null||v.trim().isEmpty()?null:v.trim().toLowerCase(Locale.ROOT);}public String getIdContains(){return idContains;}}
