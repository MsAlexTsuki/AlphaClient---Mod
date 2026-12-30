package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Case-insensitive session-ID filtering without mutating repository snapshots. */
public final class RhythmFilter {public List<RhythmAnalysis> apply(List<RhythmAnalysis> source,RhythmQuery query){List<RhythmAnalysis> out=new ArrayList<RhythmAnalysis>();if(source==null)return out;String n=query==null?null:query.getIdContains();for(RhythmAnalysis a:source)if(a!=null&&a.getSessionId()!=null&&(n==null||a.getSessionId().toLowerCase(Locale.ROOT).contains(n)))out.add(a);return out;}}
