package com.alpharip.staffmod.autotext;

import java.util.*;
public final class AutoTextSnapshot {
 private final List<AutoTextEntry> entries;
 public AutoTextSnapshot(List<AutoTextEntry> source){entries=Collections.unmodifiableList(new ArrayList<AutoTextEntry>(source));}
 public List<AutoTextEntry> getEntries(){return entries;}public int size(){return entries.size();}
}