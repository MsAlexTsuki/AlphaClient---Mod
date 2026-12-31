package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable chronological view; each entry retains its original insertion index. */
public final class DetectionEvidenceTimeline {
 public static final class Entry {
  private final int originalIndex; private final DetectionEvidenceBuilder.EvidenceItem item;
  public Entry(int index,DetectionEvidenceBuilder.EvidenceItem item){originalIndex=index;this.item=item;}
  public int getOriginalIndex(){return originalIndex;} public DetectionEvidenceBuilder.EvidenceItem getItem(){return item;}
 }
 private final List<Entry> entries;
 public DetectionEvidenceTimeline(List<Entry> entries){this.entries=Collections.unmodifiableList(new ArrayList<Entry>(entries));}
 public List<Entry> getEntries(){return entries;}
}
