package com.alpharip.staffmod.prototypes.anticheat.packet; import java.util.*;
/** Stores caller-supplied combat packet summaries; does not intercept network traffic. */
public class CombatPacketAnalyzer {public static final class CombatPacketEvent {public final long timestampMillis;public final String eventType,targetId;
 public CombatPacketEvent(long t,String type,String target){timestampMillis=t;eventType=type==null?"":type;targetId=target==null?"":target;}}
 private final List<CombatPacketEvent> events=new ArrayList<CombatPacketEvent>();
 public synchronized void recordEvent(long t,String type,String target){events.add(new CombatPacketEvent(t,type,target));}
 public synchronized List<CombatPacketEvent> getEvents(){return Collections.unmodifiableList(new ArrayList<CombatPacketEvent>(events));}
 public synchronized void clear(){events.clear();}
 public PacketEventAnalysis analyze(PacketEventQuery q){return new PacketEventService().analyze(getEvents(),q);}}