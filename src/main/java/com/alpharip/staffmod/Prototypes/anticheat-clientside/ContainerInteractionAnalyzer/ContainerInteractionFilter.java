package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
/** Optional exact container/action/slot filters and an inclusive timestamp window. */
public final class ContainerInteractionFilter {private final String containerType,actionType;private final Integer slot;private final long from,to;
 public ContainerInteractionFilter(String containerType,String actionType,Integer slot,long from,long to){if(from<0||to<from)throw new IllegalArgumentException("Invalid time window.");this.containerType=clean(containerType);this.actionType=clean(actionType);this.slot=slot;this.from=from;this.to=to;}
 public static ContainerInteractionFilter all(){return new ContainerInteractionFilter(null,null,null,0,Long.MAX_VALUE);}
 private static String clean(String s){return s==null?"":s.trim();}
 public String getContainerType(){return containerType;}public String getActionType(){return actionType;}public Integer getSlot(){return slot;}public long getFromTimestamp(){return from;}public long getToTimestamp(){return to;}
 public boolean matches(ContainerInteractionAnalyzer.Action a){return a!=null&&a.getTimestampMillis()>=from&&a.getTimestampMillis()<=to&&(containerType.isEmpty()||containerType.equalsIgnoreCase(a.getContainerType()))&&(actionType.isEmpty()||actionType.equalsIgnoreCase(a.getActionType()))&&(slot==null||slot.intValue()==a.getSlot());}
}