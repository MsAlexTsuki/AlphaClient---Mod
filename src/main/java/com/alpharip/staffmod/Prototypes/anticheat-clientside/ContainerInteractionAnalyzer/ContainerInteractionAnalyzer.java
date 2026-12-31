package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
import java.util.*;
/** Stores caller-supplied container actions; does not access Minecraft containers. */
public final class ContainerInteractionAnalyzer {
 public static final class Action {private final long timestampMillis;private final String containerType,actionType;private final int slot;
  public Action(long timestampMillis,String containerType,String actionType,int slot){this.timestampMillis=timestampMillis;this.containerType=containerType==null?"":containerType.trim();this.actionType=actionType==null?"":actionType.trim();this.slot=slot;}
  public long getTimestampMillis(){return timestampMillis;}public String getContainerType(){return containerType;}public String getActionType(){return actionType;}public int getSlot(){return slot;}}
 private final List<Action> actions=new ArrayList<Action>();
 public synchronized void add(Action action){if(action!=null)actions.add(action);}
 public synchronized List<Action> getActions(){return Collections.unmodifiableList(new ArrayList<Action>(actions));}
 public synchronized void clear(){actions.clear();}
 public ContainerInteractionAnalysis analyze(ContainerInteractionFilter filter,ContainerInteractionSettings settings){return new ContainerInteractionService().analyze(getActions(),filter,settings);}
}