package com.alpharip.staffmod.staffops.ideas;

/** Coordinates validation and descriptive review. */
public final class InvestigationRuleAnalysisService {
 private final InvestigationRuleValidator validator;private final InvestigationRuleAnalysisEngine engine;private final InvestigationRuleSettings settings;
 public InvestigationRuleAnalysisService(InvestigationRuleValidator v,InvestigationRuleAnalysisEngine e,InvestigationRuleSettings s){validator=v;engine=e;settings=s;}
 public static InvestigationRuleAnalysisService createDefault(){return new InvestigationRuleAnalysisService(new InvestigationRuleValidator(),new InvestigationRuleAnalysisEngine(),new InvestigationRuleSettings());}
 public InvestigationRuleAnalysisResult analyze(InvestigationRuleSnapshot snapshot){InvestigationRuleValidation v=validator.validate(snapshot,settings);return new InvestigationRuleAnalysisResult(v,v.isValid()?engine.analyze(snapshot):null);}
}
