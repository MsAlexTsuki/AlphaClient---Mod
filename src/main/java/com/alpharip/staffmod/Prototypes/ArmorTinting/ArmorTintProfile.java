package com.alpharip.staffmod.armortinting;
import java.util.Collections;import java.util.EnumMap;import java.util.Map;
public final class ArmorTintProfile {
 private final String id,name;private final Map<ArmorSlot,ArmorTint> tints;
 public ArmorTintProfile(String i,String n,Map<ArmorSlot,ArmorTint> values){if(i==null||i.trim().isEmpty()||n==null||n.trim().isEmpty()||values==null)throw new IllegalArgumentException("Profile ID, name, and tints are required.");id=i.trim();name=n.trim();EnumMap<ArmorSlot,ArmorTint> c=new EnumMap<ArmorSlot,ArmorTint>(ArmorSlot.class);for(Map.Entry<ArmorSlot,ArmorTint> e:values.entrySet()){if(e.getKey()==null||e.getValue()==null||e.getKey()!=e.getValue().getSlot())throw new IllegalArgumentException("Tint slot keys must match values.");c.put(e.getKey(),e.getValue());}tints=Collections.unmodifiableMap(c);}
 public String getId(){return id;}public String getName(){return name;}public Map<ArmorSlot,ArmorTint> getTints(){return tints;}public ArmorTint getTint(ArmorSlot s){return tints.get(s);}
 public ArmorTintProfile withTint(ArmorTint t){EnumMap<ArmorSlot,ArmorTint> c=new EnumMap<ArmorSlot,ArmorTint>(ArmorSlot.class);c.putAll(tints);c.put(t.getSlot(),t);return new ArmorTintProfile(id,name,c);}
 public ArmorTintProfile withName(String n){return new ArmorTintProfile(id,n,tints);}
}