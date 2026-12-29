package com.alpharip.staffmod.autocommandsonjoin;

import java.util.*;
public final class JoinCommandPlan {
 private final String serverKey;private final List<String> commands;
 public JoinCommandPlan(String key,List<String> c){serverKey=key;commands=Collections.unmodifiableList(new ArrayList<String>(c));}
 public String getServerKey(){return serverKey;}public List<String> getCommands(){return commands;}public boolean isEmpty(){return commands.isEmpty();}
}