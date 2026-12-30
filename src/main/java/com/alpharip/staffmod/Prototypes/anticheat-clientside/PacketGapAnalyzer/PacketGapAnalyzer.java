package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Stores trimmed nonblank textual observations; no packet capture or numeric gap semantics are imposed. */
public class PacketGapAnalyzer {
 private final List<String> observations=new ArrayList<String>();
 public void add(String value){if(value!=null&&!value.trim().isEmpty())observations.add(value.trim());}
 public List<String> snapshot(){return Collections.unmodifiableList(new ArrayList<String>(observations));}
 public int size(){return observations.size();}public void clear(){observations.clear();}
 public PacketGapSnapshot createSnapshot(){return new PacketGapSnapshot(snapshot());}
 public PacketGapAnalysisResult analyze(){return new PacketGapAnalysisService().analyze(createSnapshot());}
}