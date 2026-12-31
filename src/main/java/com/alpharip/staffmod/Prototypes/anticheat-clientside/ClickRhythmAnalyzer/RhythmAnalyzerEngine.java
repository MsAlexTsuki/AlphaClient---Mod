package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Pure calculations over validated timestamps; no Minecraft or input-device dependency. */
public final class RhythmAnalyzerEngine {
 public RhythmAnalysis analyze(RhythmSession session,RhythmSettings settings,long analyzedAt){
 List<Long> times=session.getTimestamps();List<RhythmInterval> intervals=new ArrayList<RhythmInterval>();List<Double> values=new ArrayList<Double>();
 for(int i=0;i<times.size()-1;i++){long a=times.get(i),b=times.get(i+1);intervals.add(new RhythmInterval(i,a,b));values.add((double)(b-a));}
 List<Double> sorted=new ArrayList<Double>(values);Collections.sort(sorted);int n=sorted.size();double min=sorted.get(0),max=sorted.get(n-1),mean=mean(sorted),median=percentile(sorted,.5D),variance=0;
 for(Double v:sorted){double d=v-mean;variance+=d*d;}variance/=n;double sd=Math.sqrt(variance),cv=mean==0?0:sd/mean;
 List<Double> deviations=new ArrayList<Double>();for(Double v:sorted)deviations.add(Math.abs(v-median));Collections.sort(deviations);
 RhythmStatistics stats=new RhythmStatistics(n,min,max,mean,median,sd,cv,percentile(deviations,.5D),mean==0?0:1000.0D/mean);
 RhythmQuantiles q=new RhythmQuantiles(min,percentile(sorted,.25D),median,percentile(sorted,.75D),max);List<RhythmWindow> windows=windows(values,settings.getWindowSize());
 return new RhythmAnalysis(session.getId(),times.size(),times.get(times.size()-1)-times.get(0),analyzedAt,intervals,stats,q,histogram(sorted,settings.getHistogramBuckets(),min,max),pattern(values,median,settings.getPatternTolerance()),windows,trend(windows));}
 private double mean(List<Double> v){double s=0;for(Double x:v)s+=x;return s/v.size();}
 private double percentile(List<Double> v,double p){double ix=p*(v.size()-1);int lo=(int)Math.floor(ix),hi=(int)Math.ceil(ix);if(lo==hi)return v.get(lo);double f=ix-lo;return v.get(lo)+(v.get(hi)-v.get(lo))*f;}
 private RhythmHistogram histogram(List<Double> v,int count,double min,double max){int[] c=new int[count];double width=max-min;for(Double x:v){int b=width==0?0:(int)((x-min)/width*count);if(b>=count)b=count-1;if(b<0)b=0;c[b]++;}List<RhythmBucket> out=new ArrayList<RhythmBucket>();for(int i=0;i<count;i++)out.add(new RhythmBucket(width==0?min:min+width*i/count,width==0?max:min+width*(i+1)/count,c[i],i==count-1));return new RhythmHistogram(out);}
 private RhythmPatternSummary pattern(List<Double> v,double median,double tolerance){List<RhythmPatternPoint> p=new ArrayList<RhythmPatternPoint>();int s=0,o=0,l=0,r=0;RhythmPatternClass previous=null;for(int i=0;i<v.size();i++){double x=v.get(i),d=median==0?0:(x-median)/median;RhythmPatternClass type=d < -tolerance?RhythmPatternClass.SHORT:d>tolerance?RhythmPatternClass.LONG:RhythmPatternClass.ON_BEAT;if(type==RhythmPatternClass.SHORT)s++;else if(type==RhythmPatternClass.LONG)l++;else o++;if(type==previous)r++;p.add(new RhythmPatternPoint(i,x,d,type));previous=type;}return new RhythmPatternSummary(p,s,o,l,r);}
 private List<RhythmWindow> windows(List<Double> v,int size){List<RhythmWindow> out=new ArrayList<RhythmWindow>();for(int start=0;start<v.size();start+=size){int end=Math.min(v.size(),start+size);double sum=0;for(int i=start;i<end;i++)sum+=v.get(i);double m=sum/(end-start),var=0;for(int i=start;i<end;i++){double d=v.get(i)-m;var+=d*d;}out.add(new RhythmWindow(start,end-start,m,Math.sqrt(var/(end-start))));}return out;}
 private RhythmTrend trend(List<RhythmWindow> w){if(w.size()<2)return new RhythmTrend(RhythmTrend.Direction.INSUFFICIENT_DATA,0,0);int split=w.size()/2;double a=0,b=0;for(int i=0;i<split;i++)a+=w.get(i).getMeanMillis();for(int i=split;i<w.size();i++)b+=w.get(i).getMeanMillis();a/=split;b/=(w.size()-split);double e=Math.max(1,Math.abs(a)*.05D);RhythmTrend.Direction d=Math.abs(b-a)<=e?RhythmTrend.Direction.STABLE:b>a?RhythmTrend.Direction.SLOWING:RhythmTrend.Direction.SPEEDING;return new RhythmTrend(d,a,b);}
}
