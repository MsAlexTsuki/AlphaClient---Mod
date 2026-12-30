package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of jump records in insertion order. */
public final class JumpSnapshot {
 private final List<JumpAnalyzer.Jump> jumps;
 public JumpSnapshot(List<JumpAnalyzer.Jump> jumps){this.jumps=Collections.unmodifiableList(new ArrayList<JumpAnalyzer.Jump>(jumps==null?Collections.<JumpAnalyzer.Jump>emptyList():jumps));}
 public List<JumpAnalyzer.Jump> getJumps(){return jumps;}public int size(){return jumps.size();}public boolean isEmpty(){return jumps.isEmpty();}
}
