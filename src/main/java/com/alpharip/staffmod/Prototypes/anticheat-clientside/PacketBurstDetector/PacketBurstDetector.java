package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Preserves the original packet-count collector and caller-defined threshold comparison. */
public class PacketBurstDetector {
 private final List<Integer> observedPacketCounts=new ArrayList<Integer>();
 public void recordWindowPacketCount(int packetCount){if(packetCount>=0)observedPacketCounts.add(Integer.valueOf(packetCount));}
 public List<Integer> getObservedPacketCounts(){return Collections.unmodifiableList(new ArrayList<Integer>(observedPacketCounts));}
 public boolean exceedsThreshold(int packetCount,int threshold){return packetCount>=0&&threshold>=0&&packetCount>threshold;}
 public void clear(){observedPacketCounts.clear();}
 public PacketBurstSnapshot createSnapshot(){return new PacketBurstSnapshot(getObservedPacketCounts());}
 public PacketBurstAnalysisResult analyze(PacketBurstSettings settings){return new PacketBurstAnalysisService().analyze(createSnapshot(),settings);}
}