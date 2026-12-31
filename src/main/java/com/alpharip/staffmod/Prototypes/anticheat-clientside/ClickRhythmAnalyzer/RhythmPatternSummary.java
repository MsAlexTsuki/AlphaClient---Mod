package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Immutable sequence of relative interval labels and adjacent repeated-category count. */
public final class RhythmPatternSummary {
 private final List<RhythmPatternPoint> points;private final int shortCount,onBeatCount,longCount,repeatedAdjacentPairs;
 public RhythmPatternSummary(List<RhythmPatternPoint> points,int shorts,int onBeat,int longs,int repeated){this.points=Collections.unmodifiableList(new ArrayList<RhythmPatternPoint>(points));shortCount=shorts;onBeatCount=onBeat;longCount=longs;repeatedAdjacentPairs=repeated;}
 public List<RhythmPatternPoint> getPoints(){return points;} public int getShortCount(){return shortCount;} public int getOnBeatCount(){return onBeatCount;} public int getLongCount(){return longCount;} public int getRepeatedAdjacentPairs(){return repeatedAdjacentPairs;}
}
