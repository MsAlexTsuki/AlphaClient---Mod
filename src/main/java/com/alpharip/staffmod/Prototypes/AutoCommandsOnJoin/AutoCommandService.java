package com.alpharip.staffmod.autocommandsonjoin;

import java.util.*;
public final class AutoCommandService {
 private final AutoCommandStore store; private final AutoCommandValidator validator=new AutoCommandValidator(); private final ServerIdentityNormalizer normalizer=new ServerIdentityNormalizer(); private long sequence;
 public AutoCommandService(AutoCommandStore s){if(s==null)throw new IllegalArgumentException("store");store=s;}
 public synchronized AutoCommandResult add(String server,String command){String e=validator.validateServer(server);if(e==null)e=validator.validateCommand(command);if(e!=null)return AutoCommandResult.rejected(e);store.add(new AutoCommand(normalizer.normalize(server),command.trim(),++sequence));return AutoCommandResult.accepted();}
 public List<String> getCommands(String server){String e=validator.validateServer(server);if(e!=null)throw new IllegalArgumentException(e);List<String> r=new ArrayList<String>();for(AutoCommand c:store.list(normalizer.normalize(server)))r.add(c.getCommand());return Collections.unmodifiableList(r);}
 public AutoCommandResult clear(String server){String e=validator.validateServer(server);if(e!=null)return AutoCommandResult.rejected(e);store.clear(normalizer.normalize(server));return AutoCommandResult.accepted();}
 public AutoCommandSnapshot snapshot(){return new AutoCommandSnapshot(store.snapshot());}
}