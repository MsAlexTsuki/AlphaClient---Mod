package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Builds adjacent transitions in the snapshot's original order. */
public final class MovementSequenceTransitionBuilder {
 public List<MovementSequenceTransition> build(MovementSequenceSnapshot snapshot){
  if(snapshot==null)throw new IllegalArgumentException("Snapshot is required.");List<MovementSequenceTransition> out=new ArrayList<MovementSequenceTransition>();
  for(int i=1;i<snapshot.size();i++)out.add(new MovementSequenceTransition(i-1,snapshot.getValues().get(i-1),i,snapshot.getValues().get(i)));
  return Collections.unmodifiableList(out);
 }
}