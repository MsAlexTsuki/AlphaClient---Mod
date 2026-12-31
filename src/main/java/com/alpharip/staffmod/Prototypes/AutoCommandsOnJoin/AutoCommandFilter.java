package com.alpharip.staffmod.autocommandsonjoin;

import java.util.*;
public final class AutoCommandFilter {
 public List<AutoCommand> filter(AutoCommandSnapshot s,AutoCommandQuery q){if(s==null||q==null)throw new IllegalArgumentException("snapshot and query");List<AutoCommand> r=new ArrayList<AutoCommand>();String server=q.getServer()==null?"":q.getServer().trim().toLowerCase(Locale.ROOT),text=q.getContains()==null?"":q.getContains().trim().toLowerCase(Locale.ROOT);for(Map.Entry<String,List<AutoCommand>> e:s.getCommands().entrySet()){if(!server.isEmpty()&&!e.getKey().equals(server))continue;for(AutoCommand c:e.getValue())if(text.isEmpty()||c.getCommand().toLowerCase(Locale.ROOT).contains(text))r.add(c);}return Collections.unmodifiableList(r);}
}