package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.List;
/** Checks analysis input shape without assigning gameplay meaning to values. */
public final class KnockbackMovementValidator {
 public KnockbackMovementValidation validate(KnockbackMovementSnapshot snapshot,KnockbackMovementSettings settings){List<String> m=new ArrayList<String>();
  if(snapshot==null)m.add("Movement snapshot is missing.");if(settings==null)m.add("Analysis settings are missing.");
  if(settings!=null&&settings.getMaximumSamples()<=0)m.add("Maximum sample count must be positive.");
  if(snapshot!=null&&settings!=null&&settings.getMaximumSamples()>0&&snapshot.size()>settings.getMaximumSamples())m.add("Snapshot exceeds the configured analysis limit.");
  if(snapshot!=null)for(int i=0;i<snapshot.size();i++){Double v=snapshot.getValues().get(i);if(v==null||Double.isNaN(v)||Double.isInfinite(v)){m.add("Null or non-finite sample at index "+i+".");break;}}
  return new KnockbackMovementValidation(m.isEmpty(),m);
 }
}
