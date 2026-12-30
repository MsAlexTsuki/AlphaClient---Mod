package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
/** Immutable observation with its zero-based original position. */
public final class PacketSequenceEntry {
 private final int index;private final String packetType;
 public PacketSequenceEntry(int index,String packetType){this.index=index;this.packetType=packetType;}
 public int getIndex(){return index;}public String getPacketType(){return packetType;}
}