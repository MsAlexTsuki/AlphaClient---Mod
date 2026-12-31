package com.alpharip.staffmod.staffops.ideas;
import java.util.*;
/** Immutable insertion-ordered defensive copy. */
public final class LadderMovementSnapshot {private final List<Double> values;
 public LadderMovementSnapshot(List<Double> v){values=Collections.unmodifiableList(new ArrayList<Double>(v==null?Collections.<Double>emptyList():v));}
 public List<Double> getValues(){return values;}public int size(){return values.size();}public boolean isEmpty(){return values.isEmpty();}}