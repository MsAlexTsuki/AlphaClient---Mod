package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters observations by caller-supplied timestamp, distance and state criteria. */
public final class NoFallFilter {
 public List<NoFallAnalyzer.FallObservation> filter(NoFallSnapshot snapshot,NoFallQuery query){
 if(snapshot==null||query==null)throw new IllegalArgumentException("Snapshot and query are required.");List<NoFallAnalyzer.FallObservation> out=new ArrayList<NoFallAnalyzer.FallObservation>();
 for(NoFallAnalyzer.FallObservation o:snapshot.getObservations()){if(o==null)continue;
 if(query.getFromMillis()!=null&&o.getTimestampMillis()<query.getFromMillis())continue;if(query.getToMillis()!=null&&o.getTimestampMillis()>query.getToMillis())continue;
 if(query.getMinimumDistance()!=null&&o.getFallDistance()<query.getMinimumDistance())continue;if(query.getMaximumDistance()!=null&&o.getFallDistance()>query.getMaximumDistance())continue;
 if(query.getLanded()!=null&&o.isLanded()!=query.getLanded())continue;if(query.getDamageReported()!=null&&o.isDamageReported()!=query.getDamageReported())continue;out.add(o);}
 return Collections.unmodifiableList(out);
 }
}