package com.alpharip.staffmod.prototypes.anticheat.packet; import java.util.*;
public final class PacketEventWindow {private final long from,to;private final List<CombatPacketAnalyzer.CombatPacketEvent> events;
 public PacketEventWindow(long f,long t,List<CombatPacketAnalyzer.CombatPacketEvent> e){from=f;to=t;events=Collections.unmodifiableList(new ArrayList<CombatPacketAnalyzer.CombatPacketEvent>(e));}
 public long getFrom(){return from;}public long getTo(){return to;}public List<CombatPacketAnalyzer.CombatPacketEvent> getEvents(){return events;}}