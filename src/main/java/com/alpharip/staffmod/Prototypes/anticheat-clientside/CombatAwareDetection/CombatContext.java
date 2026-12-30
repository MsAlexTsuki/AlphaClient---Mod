package com.alpharip.staffmod.prototypes.anticheat.combataware; import java.util.*;
public final class CombatContext {private final Map<String,String> values;
 public CombatContext(Map<String,String> src){Map<String,String> m=new LinkedHashMap<String,String>();if(src!=null)for(Map.Entry<String,String> e:src.entrySet())if(e.getKey()!=null&&!e.getKey().trim().isEmpty()&&e.getValue()!=null)m.put(e.getKey().trim(),e.getValue());values=Collections.unmodifiableMap(m);}
 public String get(String k){return k==null?null:values.get(k.trim());}public Map<String,String> values(){return values;}}