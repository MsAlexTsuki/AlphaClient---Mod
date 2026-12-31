package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters transition results by increasing/equal/decreasing direction. */
public final class PacketOrderFilter {
 public List<PacketOrderTransition> filter(List<PacketOrderTransition> transitions,PacketOrderQuery query){if(transitions==null||query==null)throw new IllegalArgumentException("Transitions and query are required.");List<PacketOrderTransition> out=new ArrayList<PacketOrderTransition>();for(PacketOrderTransition t:transitions){boolean match=query.getDirection()==PacketOrderQuery.Direction.INCREASING?t.isIncreasing():query.getDirection()==PacketOrderQuery.Direction.EQUAL?t.isEqual():t.isDecreasing();if(match)out.add(t);}return Collections.unmodifiableList(out);}
}