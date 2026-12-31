package com.alpharip.staffmod.prototypes.anticheat.clicksequence; import java.util.*;
public final class ClickSequenceResult {public final List<String> issues;public final ClickSequenceStatistics statistics;
 public ClickSequenceResult(List<String> i,ClickSequenceStatistics s){issues=Collections.unmodifiableList(new ArrayList<String>(i));statistics=s;}
 public boolean isValid(){return issues.isEmpty();}}