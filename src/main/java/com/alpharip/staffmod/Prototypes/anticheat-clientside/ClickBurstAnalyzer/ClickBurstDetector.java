package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.List;
/** Sliding-window detector over ordered timestamps. Threshold hits are descriptive only. */
public final class ClickBurstDetector {
 public ClickBurstDetection detect(List<Long> times,ClickBurstSettings cfg){
  List<ClickBurstWindow> hits=new ArrayList<ClickBurstWindow>();
  if(times==null||cfg==null||times.size()<cfg.getMinimumClicks())return new ClickBurstDetection(hits,cfg==null?0L:cfg.getWindowMillis(),cfg==null?0:cfg.getMinimumClicks(),cfg==null?0.0D:cfg.getMinimumCps());
  int right=0;
  for(int left=0;left<times.size();left++){long start=times.get(left).longValue();if(right<left)right=left;
   while(right+1<times.size()&&times.get(right+1).longValue()-start<=cfg.getWindowMillis())right++;
   int count=right-left+1;if(count>=cfg.getMinimumClicks()){long end=times.get(right).longValue(),duration=end-start;double cps=duration<=0L?Double.POSITIVE_INFINITY:(count-1)*1000.0D/duration;if(cps>=cfg.getMinimumCps())hits.add(new ClickBurstWindow(left,right,count,start,end,cps));}
  }
  return new ClickBurstDetection(hits,cfg.getWindowMillis(),cfg.getMinimumClicks(),cfg.getMinimumCps());
 }
}
