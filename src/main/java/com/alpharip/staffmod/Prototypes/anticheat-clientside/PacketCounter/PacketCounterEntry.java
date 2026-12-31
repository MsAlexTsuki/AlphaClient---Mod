package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
/** Immutable ordered entry view. */
public final class PacketCounterEntry {
 private final int index;private final String key,value;
 public PacketCounterEntry(int index,String key,String value){this.index=index;this.key=key;this.value=value;}
 public int getIndex(){return index;}public String getKey(){return key;}public String getValue(){return value;}
}