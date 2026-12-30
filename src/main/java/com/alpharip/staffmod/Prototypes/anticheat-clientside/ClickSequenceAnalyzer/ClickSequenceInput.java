package com.alpharip.staffmod.prototypes.anticheat.clicksequence; import java.util.*;
public final class ClickSequenceInput {private final String id;private final List<Long> times;
 public ClickSequenceInput(String id,List<Long> t){this.id=id==null?"":id.trim();times=t==null?Collections.<Long>emptyList():Collections.unmodifiableList(new ArrayList<Long>(t));}
 public String getId(){return id;}public List<Long> getTimestamps(){return times;}}