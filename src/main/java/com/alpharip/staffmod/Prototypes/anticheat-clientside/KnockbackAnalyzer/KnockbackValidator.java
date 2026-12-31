package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.List;
/** Validates analysis inputs without inventing combat thresholds. */
public final class KnockbackValidator {
 public KnockbackValidation validate(KnockbackSnapshot snapshot,KnockbackAnalysisSettings settings){List<String> m=new ArrayList<String>();
  if(snapshot==null)m.add("Response snapshot is missing.");if(settings==null)m.add("Analysis settings are missing.");
  if(settings!=null&&settings.getMaximumResponses()<=0)m.add("Maximum response count must be positive.");
  if(snapshot!=null&&settings!=null&&settings.getMaximumResponses()>0&&snapshot.size()>settings.getMaximumResponses())m.add("Snapshot exceeds the configured analysis limit.");
  if(snapshot!=null)for(int i=0;i<snapshot.size();i++)if(snapshot.getResponses().get(i)==null){m.add("Null response at index "+i+".");break;}
  return new KnockbackValidation(m.isEmpty(),m);
 }
}
