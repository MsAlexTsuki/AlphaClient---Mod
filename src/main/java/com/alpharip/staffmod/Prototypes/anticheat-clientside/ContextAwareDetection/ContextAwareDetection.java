package com.alpharip.staffmod.staffops.ideas;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection.*;
/** Stores context attributes supplied to a detection workflow. */
public class ContextAwareDetection {
 private final Map<String,String> context=new HashMap<String,String>();
 public synchronized void put(String key,String value){if(key!=null&&!key.trim().isEmpty()&&value!=null)context.put(key.trim(),value);}
 public synchronized String get(String key){return key==null?null:context.get(key.trim());}
 public synchronized Map<String,String> snapshot(){return Collections.unmodifiableMap(new HashMap<String,String>(context));}
 public synchronized void clear(){context.clear();}
 public ContextEvaluation evaluate(List<ContextRule> rules){return new ContextAwareDetectionService().evaluate(snapshot(),rules);}
}
