package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters immutable snapshots using caller-selected inclusive ranges. */
public final class JumpFilter {
 public List<JumpAnalyzer.Jump> filter(JumpSnapshot snapshot,JumpQuery query){
  List<JumpAnalyzer.Jump> selected=new ArrayList<JumpAnalyzer.Jump>();if(snapshot==null||query==null)return Collections.unmodifiableList(selected);
  for(JumpAnalyzer.Jump jump:snapshot.getJumps()){long duration=jump.getDurationMillis();double height=jump.getHeight();
   if(query.getMinimumDuration()!=null&&duration<query.getMinimumDuration())continue;if(query.getMaximumDuration()!=null&&duration>query.getMaximumDuration())continue;
   if(query.getMinimumHeight()!=null&&(!finite(height)||height<query.getMinimumHeight()))continue;if(query.getMaximumHeight()!=null&&(!finite(height)||height>query.getMaximumHeight()))continue;selected.add(jump);
  }return Collections.unmodifiableList(selected);
 }
 private boolean finite(double value){return !Double.isNaN(value)&&!Double.isInfinite(value);}
}
