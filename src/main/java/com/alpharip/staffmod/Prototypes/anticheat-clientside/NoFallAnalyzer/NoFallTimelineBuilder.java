package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Builds a timeline in insertion order; it does not sort by timestamp. */
public final class NoFallTimelineBuilder {
 public List<NoFallTimelineEntry> build(NoFallSnapshot snapshot){if(snapshot==null)throw new IllegalArgumentException("Snapshot is required.");List<NoFallTimelineEntry> out=new ArrayList<NoFallTimelineEntry>();
 for(int i=0;i<snapshot.size();i++){NoFallAnalyzer.FallObservation o=snapshot.getObservations().get(i);if(o!=null)out.add(new NoFallTimelineEntry(i,o));}return Collections.unmodifiableList(out);}
}