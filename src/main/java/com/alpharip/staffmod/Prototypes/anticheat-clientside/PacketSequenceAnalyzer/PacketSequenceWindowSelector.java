package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Selects an immutable portion of indexed observations. */
public final class PacketSequenceWindowSelector {
 public List<PacketSequenceEntry> select(List<PacketSequenceEntry> entries,PacketSequenceWindow window){if(entries==null||window==null)throw new IllegalArgumentException("Entries and window are required.");if(window.getEndExclusive()>entries.size())throw new IllegalArgumentException("Window exceeds observation count.");return Collections.unmodifiableList(new ArrayList<PacketSequenceEntry>(entries.subList(window.getStartInclusive(),window.getEndExclusive())));}
}