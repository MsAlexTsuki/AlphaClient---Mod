package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Searches immutable snapshot keys and values, preserving insertion order. */
public final class PacketCounterSearch {
 public List<String> search(PacketCounterSnapshot snapshot,PacketCounterQuery query){if(snapshot==null||query==null)throw new IllegalArgumentException("Snapshot and query are required.");List<String> out=new ArrayList<String>();for(java.util.Map.Entry<String,String> e:snapshot.getEntries().entrySet())if(e.getKey().toLowerCase(java.util.Locale.ROOT).contains(query.getText())||e.getValue().toLowerCase(java.util.Locale.ROOT).contains(query.getText()))out.add(e.getKey());return Collections.unmodifiableList(out);}
}