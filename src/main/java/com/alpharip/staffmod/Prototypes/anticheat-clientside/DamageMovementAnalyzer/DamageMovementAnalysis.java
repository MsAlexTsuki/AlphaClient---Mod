package com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable complete analysis result. */
public final class DamageMovementAnalysis {
 private final DamageMovementValidation validation; private final List<DamageMovementResult> results; private final DamageMovementStatistics statistics; private final DamageMovementTrend trend;
 public DamageMovementAnalysis(DamageMovementValidation v,List<DamageMovementResult> r,DamageMovementStatistics s,DamageMovementTrend t){validation=v;results=Collections.unmodifiableList(new ArrayList<DamageMovementResult>(r==null?Collections.<DamageMovementResult>emptyList():r));statistics=s;trend=t;}
 public DamageMovementValidation getValidation(){return validation;} public List<DamageMovementResult> getResults(){return results;} public DamageMovementStatistics getStatistics(){return statistics;} public DamageMovementTrend getTrend(){return trend;} public boolean isValid(){return validation!=null&&validation.isValid();}
}
