package com.alpharip.staffmod.prototypes.anticheat.combataware; import java.util.*;
/** Compatibility facade for the original caller-supplied combat context map. */
public class CombatAwareDetection {private final Map<String,String> context=new HashMap<String,String>();
 public synchronized void put(String k,String v){if(k!=null&&!k.trim().isEmpty()&&v!=null)context.put(k.trim(),v);}
 public synchronized String get(String k){return k==null?null:context.get(k.trim());}
 public synchronized Map<String,String> snapshot(){return Collections.unmodifiableMap(new HashMap<String,String>(context));}
 public synchronized void clear(){context.clear();}
 public CombatContextResult evaluate(List<CombatContextRule> rules){return new CombatContextService().evaluate(snapshot(),rules);}}