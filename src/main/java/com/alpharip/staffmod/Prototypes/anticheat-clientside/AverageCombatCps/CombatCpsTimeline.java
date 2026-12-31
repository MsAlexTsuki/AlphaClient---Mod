package com.alpharip.staffmod.averagecombatcps;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Builds fixed-width timeline points from already bucketed caller data. */
public final class CombatCpsTimeline{
 public List<CombatCpsTimelinePoint> build(List<CombatCpsSample> buckets,long bucketWidthMillis){List<CombatCpsTimelinePoint> out=new ArrayList<CombatCpsTimelinePoint>();if(buckets==null||bucketWidthMillis<=0)return Collections.unmodifiableList(out);long start=0;for(CombatCpsSample s:buckets){if(s==null)continue;out.add(new CombatCpsTimelinePoint(start,s.getClickCount(),s.getDurationMillis()));start+=bucketWidthMillis;}return Collections.unmodifiableList(out);}
}