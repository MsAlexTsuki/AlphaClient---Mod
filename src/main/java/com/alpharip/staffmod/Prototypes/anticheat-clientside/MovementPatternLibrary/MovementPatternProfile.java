package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable aggregate profile; frequencies are exact numeric-value counts, not inferred classes. */
public final class MovementPatternProfile {
 private final MovementPatternStatistics statistics;private final List<Double> sortedValues;
 public MovementPatternProfile(MovementPatternStatistics statistics,List<Double> sortedValues){this.statistics=statistics;this.sortedValues=Collections.unmodifiableList(new ArrayList<Double>(sortedValues));}
 public MovementPatternStatistics getStatistics(){return statistics;}public List<Double> getSortedValues(){return sortedValues;}
}