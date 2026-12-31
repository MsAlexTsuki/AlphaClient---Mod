package com.alpharip.staffmod.StaffCommandPalette;
import java.util.*;
public final class PaletteCommandRegistry {
 private final Map<String,PaletteCommand> commands=new LinkedHashMap<String,PaletteCommand>();
 public synchronized void register(PaletteCommand c){if(c==null)throw new IllegalArgumentException("command required");if(commands.containsKey(c.getId()))throw new IllegalArgumentException("Duplicate command id: "+c.getId());commands.put(c.getId(),c);}
 public synchronized boolean unregister(String id){return commands.remove(req(id))!=null;}public synchronized PaletteCommand get(String id){return commands.get(req(id));}
 public synchronized List<PaletteCommand> getAll(){return Collections.unmodifiableList(new ArrayList<PaletteCommand>(commands.values()));}public synchronized int size(){return commands.size();}
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("id required");return s.trim();}
}