package com.alpharip.staffmod.prototypes.anticheat.combataware; import java.util.*;
public final class CombatContextBuilder {private final Map<String,String> values=new LinkedHashMap<String,String>();
 public CombatContextBuilder put(String k,String v){if(k!=null&&!k.trim().isEmpty()&&v!=null)values.put(k.trim(),v);return this;}
 public CombatContextBuilder putAll(Map<String,String> m){if(m!=null)for(Map.Entry<String,String> e:m.entrySet())put(e.getKey(),e.getValue());return this;}
 public CombatContextBuilder remove(String k){if(k!=null)values.remove(k.trim());return this;}public CombatContext build(){return new CombatContext(values);}}