package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
/** Validated exact or substring query over packet-type labels. */
public final class PacketSequenceQuery {
 private final String value;private final boolean exact,ignoreCase;
 public PacketSequenceQuery(String value,boolean exact,boolean ignoreCase){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException("Query must not be blank.");this.value=value.trim();this.exact=exact;this.ignoreCase=ignoreCase;}
 public String getValue(){return value;}public boolean isExact(){return exact;}public boolean isIgnoreCase(){return ignoreCase;}
}