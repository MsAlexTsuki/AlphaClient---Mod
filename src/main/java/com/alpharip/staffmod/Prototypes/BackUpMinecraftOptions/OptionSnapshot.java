package com.alpharip.staffmod.Prototypes.BackUpMinecraftOptions;
import java.util.*;
public final class OptionSnapshot {private final Map<String,String> values;private final long capturedAt;
 public OptionSnapshot(Map<String,String> source,long time){if(source==null)throw new IllegalArgumentException("Values required");TreeMap<String,String> copy=new TreeMap<String,String>();for(Map.Entry<String,String> e:source.entrySet()){if(e.getKey()==null||e.getValue()==null)throw new IllegalArgumentException("Null option");copy.put(e.getKey(),e.getValue());}values=Collections.unmodifiableMap(copy);capturedAt=time;}
 public Map<String,String> getValues(){return values;}public long getCapturedAt(){return capturedAt;}public int size(){return values.size();}
}