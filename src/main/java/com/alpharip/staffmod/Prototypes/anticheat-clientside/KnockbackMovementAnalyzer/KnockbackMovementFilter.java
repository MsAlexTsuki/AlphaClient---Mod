package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters finite scalar observations without modifying the source snapshot. */
public final class KnockbackMovementFilter {public List<Double> filter(KnockbackMovementSnapshot snapshot,KnockbackMovementQuery query){List<Double> out=new ArrayList<Double>();if(snapshot==null||query==null)return Collections.unmodifiableList(out);
 for(Double boxed:snapshot.getValues()){if(boxed==null||Double.isNaN(boxed)||Double.isInfinite(boxed))continue;double v=boxed;if(query.getMinimum()!=null&&v<query.getMinimum())continue;if(query.getMaximum()!=null&&v>query.getMaximum())continue;if(query.getNegative()!=null&&query.getNegative()!=(v<0))continue;if(query.getZero()!=null&&query.getZero()!=(v==0))continue;if(query.getPositive()!=null&&query.getPositive()!=(v>0))continue;out.add(v);}return Collections.unmodifiableList(out);}
}
