package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters indexed observations while retaining original order. */
public final class PacketSequenceFilter {
 public List<PacketSequenceEntry> filter(List<PacketSequenceEntry> entries,PacketSequenceQuery query){if(entries==null||query==null)throw new IllegalArgumentException("Entries and query are required.");List<PacketSequenceEntry> out=new ArrayList<PacketSequenceEntry>();String needle=query.isIgnoreCase()?query.getValue().toLowerCase(java.util.Locale.ROOT):query.getValue();for(PacketSequenceEntry e:entries){String candidate=query.isIgnoreCase()?e.getPacketType().toLowerCase(java.util.Locale.ROOT):e.getPacketType();if(query.isExact()?candidate.equals(needle):candidate.contains(needle))out.add(e);}return Collections.unmodifiableList(out);}
}