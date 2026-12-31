package com.alpharip.staffmod.StaffCommandPalette;
import java.util.*;
public final class PaletteSearchResult {
 private final List<PaletteCommand> commands;private final int totalMatches;
 public PaletteSearchResult(List<PaletteCommand> c,int t){commands=Collections.unmodifiableList(new ArrayList<PaletteCommand>(c==null?Collections.<PaletteCommand>emptyList():c));totalMatches=t;}
 public List<PaletteCommand> getCommands(){return commands;}public int getTotalMatches(){return totalMatches;}
}