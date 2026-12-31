package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of scalar observations. */
public final class KnockbackMovementSnapshot {
 private final List<Double> values;
 public KnockbackMovementSnapshot(List<Double> values){this.values=Collections.unmodifiableList(new ArrayList<Double>(values==null?Collections.<Double>emptyList():values));}
 public List<Double> getValues(){return values;}public int size(){return values.size();}public boolean isEmpty(){return values.isEmpty();}
}
