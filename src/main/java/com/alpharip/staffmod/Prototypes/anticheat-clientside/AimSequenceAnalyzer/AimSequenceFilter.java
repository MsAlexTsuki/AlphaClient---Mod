package com.alpharip.staffmod.aimsequenceanalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Inclusive timestamp filter preserving arrival order. */
public final class AimSequenceFilter {
 private AimSequenceFilter(){}
 public static List<AimSequencePoint> apply(List<AimSequencePoint> points,AimSequenceQuery query){if(points==null)return Collections.emptyList();AimSequenceQuery q=query==null?AimSequenceQuery.all():query;List<AimSequencePoint> out=new ArrayList<AimSequencePoint>();for(AimSequencePoint point:points){long t=point.getTimestampMillis();if(q.getFromMillis()!=null&&t<q.getFromMillis())continue;if(q.getToMillis()!=null&&t>q.getToMillis())continue;out.add(point);}return Collections.unmodifiableList(out);}
}