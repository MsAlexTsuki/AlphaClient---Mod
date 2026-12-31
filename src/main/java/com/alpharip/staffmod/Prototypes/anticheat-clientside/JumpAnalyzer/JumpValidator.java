package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without inventing gameplay thresholds. */
public final class JumpValidator {
 public JumpValidation validate(JumpSnapshot snapshot,JumpAnalysisSettings settings){
  List<String> m=new ArrayList<String>();if(snapshot==null)m.add("Jump snapshot is missing.");if(settings==null)m.add("Analysis settings are missing.");
  if(settings!=null&&settings.getMaximumJumps()<=0)m.add("Maximum jump count must be greater than zero.");
  if(snapshot!=null&&settings!=null&&settings.getMaximumJumps()>0&&snapshot.size()>settings.getMaximumJumps())m.add("Snapshot exceeds the configured analysis limit.");
  if(snapshot!=null)for(int i=0;i<snapshot.size();i++)if(snapshot.getJumps().get(i)==null){m.add("Null jump record at index "+i+".");break;}
  return new JumpValidation(m.isEmpty(),m);
 }
}
