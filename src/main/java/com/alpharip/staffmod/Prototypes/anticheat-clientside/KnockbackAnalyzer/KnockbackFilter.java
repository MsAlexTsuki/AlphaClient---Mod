package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters snapshots using caller-defined inclusive ranges. */
public final class KnockbackFilter {public List<KnockbackAnalyzer.Response> filter(KnockbackSnapshot snapshot,KnockbackQuery query){List<KnockbackAnalyzer.Response> selected=new ArrayList<KnockbackAnalyzer.Response>();if(snapshot==null||query==null)return Collections.unmodifiableList(selected);
 for(KnockbackAnalyzer.Response r:snapshot.getResponses()){long t=r.getTimestampMillis();double e=r.getExpectedDistance(),o=r.getObservedDistance();if(query.getMinimumTimestamp()!=null&&t<query.getMinimumTimestamp())continue;if(query.getMaximumTimestamp()!=null&&t>query.getMaximumTimestamp())continue;if(query.getMinimumExpected()!=null&&(!finite(e)||e<query.getMinimumExpected()))continue;if(query.getMaximumExpected()!=null&&(!finite(e)||e>query.getMaximumExpected()))continue;if(query.getMinimumObserved()!=null&&(!finite(o)||o<query.getMinimumObserved()))continue;if(query.getMaximumObserved()!=null&&(!finite(o)||o>query.getMaximumObserved()))continue;selected.add(r);}return Collections.unmodifiableList(selected);}
 private boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
}
