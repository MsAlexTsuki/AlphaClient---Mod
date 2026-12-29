package com.alpharip.staffmod.autocommandsonjoin;

import java.util.*;
public final class AutoCommandSnapshot {
 private final Map<String,List<AutoCommand>> commands;
 public AutoCommandSnapshot(Map<String,List<AutoCommand>> source){Map<String,List<AutoCommand>> c=new LinkedHashMap<String,List<AutoCommand>>();for(Map.Entry<String,List<AutoCommand>> e:source.entrySet())c.put(e.getKey(),Collections.unmodifiableList(new ArrayList<AutoCommand>(e.getValue())));commands=Collections.unmodifiableMap(c);}
 public Map<String,List<AutoCommand>> getCommands(){return commands;} public int getServerCount(){return commands.size();}
 public int getCommandCount(){int n=0;for(List<AutoCommand> v:commands.values())n+=v.size();return n;}
}