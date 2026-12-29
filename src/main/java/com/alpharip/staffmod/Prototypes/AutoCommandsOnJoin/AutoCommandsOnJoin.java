package com.alpharip.staffmod.autocommandsonjoin;

import java.util.List;
/** Compatibility facade for explicitly configured per-server join commands. */
public final class AutoCommandsOnJoin {
 private final AutoCommandService service; private boolean enabled;
 public AutoCommandsOnJoin(){this(new AutoCommandService(new InMemoryAutoCommandStore()));}
 public AutoCommandsOnJoin(AutoCommandService service){if(service==null)throw new IllegalArgumentException("service");this.service=service;}
 public synchronized void setEnabled(boolean value){enabled=value;}
 public synchronized boolean isEnabled(){return enabled;}
 public AutoCommandResult add(String server,String command){return service.add(server,command);}
 public List<String> getCommands(String server){return service.getCommands(server);}
 public AutoCommandResult clear(String server){return service.clear(server);}
 public AutoCommandService getService(){return service;}
}