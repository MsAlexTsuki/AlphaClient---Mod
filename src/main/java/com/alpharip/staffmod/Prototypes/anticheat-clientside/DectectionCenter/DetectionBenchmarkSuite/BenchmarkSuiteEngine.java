package com.alpharip.staffmod.detectioncenter.benchmarksuite;
/** Feature-specific domain algorithms for DetectionBenchmarkSuite: minimum, maximum, mean, median and p95 statistics. */
public final class BenchmarkSuiteEngine {
 public static final class Statistics {public final int count;public final double min,max,mean,median,p95;private Statistics(int c,double a,double b,double m,double d,double p){count=c;min=a;max=b;mean=m;median=d;p95=p;}}
public Statistics summarize(java.util.List<Double> values){
 java.util.List<Double> v=finite(values);if(v.isEmpty())return new Statistics(0,0,0,0,0,0);
 java.util.Collections.sort(v);double sum=0;for(double x:v)sum+=x;return new Statistics(v.size(),v.get(0),v.get(v.size()-1),sum/v.size(),percentile(v,.5),percentile(v,.95));
}
private java.util.List<Double> finite(java.util.List<Double> in){java.util.List<Double> out=new java.util.ArrayList<Double>();if(in!=null)for(Double x:in)if(x!=null&&!Double.isNaN(x)&&!Double.isInfinite(x))out.add(x);return out;}
private double percentile(java.util.List<Double> v,double p){return v.get(Math.max(0,(int)Math.ceil(p*v.size())-1));}
}