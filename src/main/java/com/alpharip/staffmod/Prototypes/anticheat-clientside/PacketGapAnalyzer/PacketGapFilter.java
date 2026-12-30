package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters observation values by case-insensitive substring while preserving original order. */
public final class PacketGapFilter {
 public List<PacketGapObservation> filter(List<PacketGapObservation> input,PacketGapQuery query){if(input==null||query==null)throw new IllegalArgumentException("Observations and query are required.");List<PacketGapObservation> out=new ArrayList<PacketGapObservation>();for(PacketGapObservation o:input)if(o.getValue().toLowerCase(java.util.Locale.ROOT).contains(query.getQuery()))out.add(o);return Collections.unmodifiableList(out);}
}