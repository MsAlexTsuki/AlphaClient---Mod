package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
import java.util.*;
public final class ContainerInteractionValidator {public ContainerInteractionValidationResult validate(List<ContainerInteractionAnalyzer.Action> actions,ContainerInteractionSettings settings){
 List<String> issues=new ArrayList<String>();if(actions==null)issues.add("Action list is missing.");else{if(settings!=null&&actions.size()>settings.getMaximumActions())issues.add("Action count exceeds configured maximum.");long previous=-1;
 for(int i=0;i<actions.size();i++){ContainerInteractionAnalyzer.Action a=actions.get(i);if(a==null){issues.add("Action "+i+" is null.");continue;}if(a.getTimestampMillis()<0)issues.add("Action "+i+" has a negative timestamp.");if(a.getContainerType().isEmpty())issues.add("Action "+i+" has an empty container type.");if(a.getActionType().isEmpty())issues.add("Action "+i+" has an empty action type.");if(previous>=0&&a.getTimestampMillis()<previous)issues.add("Action "+i+" is not in timestamp order.");previous=a.getTimestampMillis();}}
 if(settings==null)issues.add("Analysis settings are missing.");return new ContainerInteractionValidationResult(issues);
}}