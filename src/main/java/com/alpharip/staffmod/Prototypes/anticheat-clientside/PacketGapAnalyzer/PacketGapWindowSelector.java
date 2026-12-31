package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Selects an immutable index range without modifying the source sequence. */
public final class PacketGapWindowSelector {
 public List<PacketGapObservation> select(List<PacketGapObservation> input,PacketGapWindow window){if(input==null||window==null)throw new IllegalArgumentException("Observations and window are required.");if(window.getEndExclusive()>input.size())throw new IllegalArgumentException("Window exceeds observation count.");return Collections.unmodifiableList(new ArrayList<PacketGapObservation>(input.subList(window.getStartInclusive(),window.getEndExclusive())));}
}