package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Selects records in an inclusive timestamp interval, preserving insertion order. */
public final class NoFallWindowSelector {
 public List<NoFallAnalyzer.FallObservation> select(NoFallSnapshot snapshot,NoFallTimeWindow window){if(snapshot==null||window==null)throw new IllegalArgumentException("Snapshot and window are required.");List<NoFallAnalyzer.FallObservation> out=new ArrayList<NoFallAnalyzer.FallObservation>();
 for(NoFallAnalyzer.FallObservation o:snapshot.getObservations())if(o!=null&&o.getTimestampMillis()>=window.getStartMillis()&&o.getTimestampMillis()<=window.getEndMillis())out.add(o);return Collections.unmodifiableList(out);}
}