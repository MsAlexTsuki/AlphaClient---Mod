package com.alpharip.staffmod.prototypes.anticheat.combataware; import java.util.Map;
public final class CombatContextSnapshot {private final long timestamp;private final CombatContext context;
 public CombatContextSnapshot(long t,CombatContext c){timestamp=t;context=c==null?new CombatContext(null):c;}
 public long getTimestamp(){return timestamp;}public Map<String,String> getValues(){return context.values();}public CombatContext getContext(){return context;}}