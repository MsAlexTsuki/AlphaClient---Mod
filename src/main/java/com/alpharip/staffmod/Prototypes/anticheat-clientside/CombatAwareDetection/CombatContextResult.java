package com.alpharip.staffmod.prototypes.anticheat.combataware; import java.util.*;
public final class CombatContextResult {private final List<CombatContextMatch> matches;
 public CombatContextResult(List<CombatContextMatch> m){matches=Collections.unmodifiableList(new ArrayList<CombatContextMatch>(m));}
 public List<CombatContextMatch> getMatches(){return matches;}public int getMatchedCount(){int n=0;for(CombatContextMatch m:matches)if(m.matched)n++;return n;}
 public boolean allMatched(){return !matches.isEmpty()&&getMatchedCount()==matches.size();}}