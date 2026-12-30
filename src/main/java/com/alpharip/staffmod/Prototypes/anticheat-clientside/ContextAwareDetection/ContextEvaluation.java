package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable aggregate validation and rule results. */
public final class ContextEvaluation {
 private final ContextRuleValidation validation; private final List<ContextRuleResult> results;
 public ContextEvaluation(ContextRuleValidation v,List<ContextRuleResult> r){validation=v;results=Collections.unmodifiableList(new ArrayList<ContextRuleResult>(r==null?Collections.<ContextRuleResult>emptyList():r));}
 public ContextRuleValidation getValidation(){return validation;} public List<ContextRuleResult> getResults(){return results;}
 public int getMatchedCount(){int n=0;for(ContextRuleResult r:results)if(r.isMatched())n++;return n;}
 public int getUnmatchedCount(){return results.size()-getMatchedCount();}
 public boolean isValid(){return validation!=null&&validation.isValid();}
 public boolean allRulesMatched(){return isValid()&&!results.isEmpty()&&getMatchedCount()==results.size();}
}
