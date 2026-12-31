package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
/** Validated case-insensitive substring query. */
public final class PacketGapQuery {
 private final String query;public PacketGapQuery(String query){if(query==null||query.trim().isEmpty())throw new IllegalArgumentException("Query must not be blank.");this.query=query.trim().toLowerCase(java.util.Locale.ROOT);}
 public String getQuery(){return query;}
}