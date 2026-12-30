package com.alpharip.staffmod.detectioncenter.debuggraph;
/** Feature-specific domain algorithms for DetectionDebugGraph: timestamp-ordered numeric series extraction. */
public final class DebugGraphEngine {
 public static final class Point {public final long time;public final double value;public Point(long t,double v){time=t;value=v;}}
public java.util.List<Point> numericSeries(java.util.List<DebugGraphRecord> records,String series){
 java.util.List<Point> out=new java.util.ArrayList<Point>();if(records!=null)for(DebugGraphRecord r:records)if(r!=null&&(series==null||series.equals(r.getKind())))try{double v=Double.parseDouble(r.getPayload());if(!Double.isNaN(v)&&!Double.isInfinite(v))out.add(new Point(r.getTimestampMillis(),v));}catch(NumberFormatException ignored){}
 java.util.Collections.sort(out,new java.util.Comparator<Point>(){public int compare(Point a,Point b){return Long.compare(a.time,b.time);}});return java.util.Collections.unmodifiableList(out);
}
}