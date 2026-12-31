package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
import java.util.*;
/** Immutable filtered timeline of supplied container actions. */
public final class ContainerInteractionTimeline {private final List<ContainerInteractionAnalyzer.Action> actions;
 public ContainerInteractionTimeline(List<ContainerInteractionAnalyzer.Action> actions){this.actions=Collections.unmodifiableList(new ArrayList<ContainerInteractionAnalyzer.Action>(actions));}
 public List<ContainerInteractionAnalyzer.Action> getActions(){return actions;}public int size(){return actions.size();}public boolean isEmpty(){return actions.isEmpty();}
}