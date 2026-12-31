package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Selects an immutable portion of a sequence snapshot. */
public final class PacketOrderWindowSelector {
 public PacketOrderSnapshot select(PacketOrderSnapshot snapshot,PacketOrderWindow window){if(snapshot==null||window==null)throw new IllegalArgumentException("Snapshot and window are required.");if(window.getEndExclusive()>snapshot.size())throw new IllegalArgumentException("Window exceeds sequence count.");return new PacketOrderSnapshot(snapshot.getSequenceNumbers().subList(window.getStartInclusive(),window.getEndExclusive()));}
}