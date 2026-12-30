package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
public final class ContainerInteractionAnalysis {private final ContainerInteractionValidationResult validation;private final ContainerInteractionTimeline timeline;private final ContainerInteractionStatistics statistics;
 public ContainerInteractionAnalysis(ContainerInteractionValidationResult v,ContainerInteractionTimeline t,ContainerInteractionStatistics s){validation=v;timeline=t;statistics=s;}
 public ContainerInteractionValidationResult getValidation(){return validation;}public ContainerInteractionTimeline getTimeline(){return timeline;}public ContainerInteractionStatistics getStatistics(){return statistics;}
}