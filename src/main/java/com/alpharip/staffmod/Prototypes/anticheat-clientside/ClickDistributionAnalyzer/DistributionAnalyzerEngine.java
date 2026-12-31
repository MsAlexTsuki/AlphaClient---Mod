package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.HashMap;import java.util.List;import java.util.Map;
/** Calculates descriptive statistics, quantiles, histogram, frequencies and Tukey outliers. */
public final class DistributionAnalyzerEngine {
 public DistributionAnalysis analyze(ClickDistributionDataset d,ClickDistributionSettings cfg){List<Double>v=d.getValues(),sorted=new ArrayList<Double>(v);Collections.sort(sorted);int n=v.size();double min=n==0?0:sorted.get(0),max=n==0?0:sorted.get(n-1),mean=0,m2=0,m3=0,m4=0;int k=0;
  for(Double boxed:v){double x=boxed.doubleValue();int old=k++;double delta=x-mean,deltaN=delta/k,term=delta*deltaN*old;m4+=term*deltaN*deltaN*(k*k-3*k+3)+6*deltaN*deltaN*m2-4*deltaN*m3;m3+=term*deltaN*(k-2)-3*deltaN*m2;m2+=term;mean+=deltaN;}
  double variance=n==0?0:m2/n,sd=Math.sqrt(Math.max(0,variance)),skew=n<3||sd==0?0:(m3/n)/Math.pow(sd,3),kurt=n<4||variance==0?0:(m4/n)/(variance*variance)-3,sum=mean*n;
  DistributionStatistics st=new DistributionStatistics(n,new java.util.HashSet<Double>(v).size(),sum,mean,variance,sd,min,max,skew,kurt);
  DistributionQuantiles q=new DistributionQuantiles(percentile(sorted,0),percentile(sorted,.25),percentile(sorted,.5),percentile(sorted,.75),percentile(sorted,1));
  DistributionHistogram h=histogram(sorted,cfg.getBucketCount(),min,max);DistributionFrequencyTable ft=frequencies(v,cfg.getTopFrequencyLimit());double iqr=q.getInterquartileRange(),lo=q.getQ1()-1.5*iqr,hi=q.getQ3()+1.5*iqr;List<DistributionOutlier>outs=new ArrayList<DistributionOutlier>();for(int i=0;i<v.size();i++){double x=v.get(i);if(x<lo)outs.add(new DistributionOutlier(i,x,true));else if(x>hi)outs.add(new DistributionOutlier(i,x,false));}
  DistributionShape shape=n<3?DistributionShape.INSUFFICIENT_DATA:Math.abs(skew)<.5?DistributionShape.APPROXIMATELY_SYMMETRIC:skew<0?DistributionShape.LEFT_SKEWED:DistributionShape.RIGHT_SKEWED;
  return new DistributionAnalysis(d.getId(),st,q,h,ft,new DistributionOutlierAnalysis(lo,hi,outs),shape);
 }
 private double percentile(List<Double>s,double p){if(s.isEmpty())return 0;double pos=p*(s.size()-1);int l=(int)Math.floor(pos),u=(int)Math.ceil(pos);return s.get(l)+(s.get(u)-s.get(l))*(pos-l);}
 private DistributionHistogram histogram(List<Double>s,int count,double min,double max){List<DistributionBucket>b=new ArrayList<DistributionBucket>();if(s.isEmpty())return new DistributionHistogram(b);if(min==max){b.add(new DistributionBucket(min,max,s.size(),true));return new DistributionHistogram(b);}int[]c=new int[count];double width=(max-min)/count;for(Double x:s){int i=(int)((x-min)/width);if(i<0)i=0;if(i>=count)i=count-1;c[i]++;}for(int i=0;i<count;i++)b.add(new DistributionBucket(min+i*width,i==count-1?max:min+(i+1)*width,c[i],i==count-1));return new DistributionHistogram(b);}
 private DistributionFrequencyTable frequencies(List<Double>v,int limit){Map<Double,Integer>m=new HashMap<Double,Integer>();for(Double x:v){Integer c=m.get(x);m.put(x,c==null?1:c+1);}List<DistributionFrequency>r=new ArrayList<DistributionFrequency>();for(Map.Entry<Double,Integer>e:m.entrySet())r.add(new DistributionFrequency(e.getKey(),e.getValue()));Collections.sort(r,new java.util.Comparator<DistributionFrequency>(){public int compare(DistributionFrequency a,DistributionFrequency b){int c=Integer.compare(b.getCount(),a.getCount());return c!=0?c:Double.compare(a.getValue(),b.getValue());}});if(r.size()>limit)r=new ArrayList<DistributionFrequency>(r.subList(0,limit));return new DistributionFrequencyTable(r);}
}
