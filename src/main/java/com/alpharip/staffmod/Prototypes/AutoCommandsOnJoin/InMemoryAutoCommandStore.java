package com.alpharip.staffmod.autocommandsonjoin;

import java.util.*;
public final class InMemoryAutoCommandStore implements AutoCommandStore {
 private final Map<String,List<AutoCommand>> values=new LinkedHashMap<String,List<AutoCommand>>();
 public synchronized List<AutoCommand> list(String key){List<AutoCommand> v=values.get(key);return v==null?Collections.<AutoCommand>emptyList():Collections.unmodifiableList(new ArrayList<AutoCommand>(v));}
 public synchronized void add(AutoCommand c){List<AutoCommand> v=values.get(c.getServerKey());if(v==null){v=new ArrayList<AutoCommand>();values.put(c.getServerKey(),v);}v.add(c);}
 public synchronized void clear(String key){values.remove(key);}
 public synchronized Map<String,List<AutoCommand>> snapshot(){Map<String,List<AutoCommand>> c=new LinkedHashMap<String,List<AutoCommand>>();for(Map.Entry<String,List<AutoCommand>> e:values.entrySet())c.put(e.getKey(),Collections.unmodifiableList(new ArrayList<AutoCommand>(e.getValue())));return Collections.unmodifiableMap(c);}
}