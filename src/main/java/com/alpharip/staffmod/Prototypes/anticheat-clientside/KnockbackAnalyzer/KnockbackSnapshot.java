package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of response measurements in insertion order. */
public final class KnockbackSnapshot {
 private final List<KnockbackAnalyzer.Response> responses;
 public KnockbackSnapshot(List<KnockbackAnalyzer.Response> responses){this.responses=Collections.unmodifiableList(new ArrayList<KnockbackAnalyzer.Response>(responses==null?Collections.<KnockbackAnalyzer.Response>emptyList():responses));}
 public List<KnockbackAnalyzer.Response> getResponses(){return responses;}public int size(){return responses.size();}public boolean isEmpty(){return responses.isEmpty();}
}
