package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
import java.util.*;
public final class ContainerInteractionAnalyzerEngine {public ContainerInteractionAnalysis analyze(List<ContainerInteractionAnalyzer.Action> actions,ContainerInteractionFilter filter,ContainerInteractionSettings settings){
 ContainerInteractionValidationResult validation=new ContainerInteractionValidator().validate(actions,settings);List<ContainerInteractionAnalyzer.Action> selected=new ArrayList<ContainerInteractionAnalyzer.Action>();
 if(validation.isValid()){ContainerInteractionFilter effective=filter==null?ContainerInteractionFilter.all():filter;for(ContainerInteractionAnalyzer.Action a:actions)if(effective.matches(a))selected.add(a);}
 ContainerInteractionTimeline timeline=new ContainerInteractionTimeline(selected);ContainerInteractionStatistics stats=new ContainerInteractionStatistics(actions,selected,settings==null?ContainerInteractionSettings.defaults():settings);return new ContainerInteractionAnalysis(validation,timeline,stats);
}}