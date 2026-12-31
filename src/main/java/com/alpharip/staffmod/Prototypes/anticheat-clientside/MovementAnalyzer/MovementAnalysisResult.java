package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class MovementAnalysisResult {
 private final MovementValidation validation;private final MovementStatistics statistics;private final List<MovementTransition> transitions;
 public MovementAnalysisResult(MovementValidation v,MovementStatistics s,List<MovementTransition> t){validation=v;statistics=s;transitions=Collections.unmodifiableList(new ArrayList<MovementTransition>(t));}
 public MovementValidation getValidation(){return validation;}public MovementStatistics getStatistics(){return statistics;}public List<MovementTransition> getTransitions(){return transitions;}public boolean isValid(){return validation!=null&&validation.isValid();}
}