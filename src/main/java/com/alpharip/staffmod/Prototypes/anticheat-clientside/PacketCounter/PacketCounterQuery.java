package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
/** Case-insensitive substring query over keys and values. */
public final class PacketCounterQuery {
 private final String text;public PacketCounterQuery(String text){if(text==null||text.trim().isEmpty())throw new IllegalArgumentException("Query must not be blank.");this.text=text.trim().toLowerCase(java.util.Locale.ROOT);}
 public String getText(){return text;}
}