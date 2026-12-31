package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters evaluated windows without changing their source order. */
public final class PacketBurstFilter {
 public List<PacketBurstWindowResult> filter(PacketBurstAnalysisResult result,PacketBurstQuery query){if(result==null||query==null)throw new IllegalArgumentException("Result and query are required.");List<PacketBurstWindowResult> out=new ArrayList<PacketBurstWindowResult>();
 for(PacketBurstWindowResult w:result.getWindowResults()){if(query.getMinimum()!=null&&w.getPacketCount()<query.getMinimum())continue;if(query.getMaximum()!=null&&w.getPacketCount()>query.getMaximum())continue;if(query.getExceeded()!=null&&w.exceedsThreshold()!=query.getExceeded())continue;out.add(w);}return Collections.unmodifiableList(out);}
}