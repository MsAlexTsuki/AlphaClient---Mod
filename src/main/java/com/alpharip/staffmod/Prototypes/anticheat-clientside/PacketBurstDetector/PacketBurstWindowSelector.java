package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Selects a range of original window counts without mutating the snapshot. */
public final class PacketBurstWindowSelector {
 public List<Integer> select(PacketBurstSnapshot snapshot,PacketBurstWindow window){if(snapshot==null||window==null)throw new IllegalArgumentException("Snapshot and window are required.");if(window.getEndExclusive()>snapshot.size())throw new IllegalArgumentException("Window exceeds snapshot size.");return Collections.unmodifiableList(new ArrayList<Integer>(snapshot.getCounts().subList(window.getStartInclusive(),window.getEndExclusive())));}
}