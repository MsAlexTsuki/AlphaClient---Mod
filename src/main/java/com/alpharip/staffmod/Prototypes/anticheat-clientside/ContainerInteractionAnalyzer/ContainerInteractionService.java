package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
import java.util.*;
public final class ContainerInteractionService {public ContainerInteractionAnalysis analyze(List<ContainerInteractionAnalyzer.Action> actions,ContainerInteractionFilter filter,ContainerInteractionSettings settings){return new ContainerInteractionAnalyzerEngine().analyze(actions,filter,settings);}}