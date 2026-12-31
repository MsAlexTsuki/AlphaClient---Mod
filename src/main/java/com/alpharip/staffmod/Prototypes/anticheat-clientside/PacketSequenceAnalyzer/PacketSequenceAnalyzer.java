package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Stores ordered packet-type observations supplied by callers; performs no packet capture. */
public class PacketSequenceAnalyzer {
 private final List<String> observations=new ArrayList<String>();
 public void add(String value){if(value!=null&&!value.trim().isEmpty())observations.add(value.trim());}
 public List<String> snapshot(){return Collections.unmodifiableList(new ArrayList<String>(observations));}
 public int size(){return observations.size();}public void clear(){observations.clear();}
 public PacketSequenceSnapshot createSnapshot(){return new PacketSequenceSnapshot(snapshot());}
 public PacketSequenceAnalysisResult analyze(){return new PacketSequenceAnalysisService().analyze(createSnapshot());}
}