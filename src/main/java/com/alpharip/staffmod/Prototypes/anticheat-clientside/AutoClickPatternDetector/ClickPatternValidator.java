package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.List;
/** Validates chronological timestamps and every configurable analysis bound. */
public final class ClickPatternValidator{
 public String validate(List<Long> times,ClickPatternSettings s){
  if(times==null)return "Timestamp list must not be null.";if(s==null)return "Settings must not be null.";
  if(s.getMinimumSamples()<2)return "Minimum samples must be at least 2.";
  if(s.getMaximumSamples()<s.getMinimumSamples())return "Maximum samples must be >= minimum samples.";
  if(times.size()>s.getMaximumSamples())return "Timestamp count exceeds configured maximum.";
  if(s.getBurstThresholdMillis()<0)return "Burst threshold must not be negative.";
  double c=s.getConsistencyThreshold();if(Double.isNaN(c)||Double.isInfinite(c)||c<0)return "Consistency threshold must be finite and non-negative.";
  if(s.getHistoryLimit()<0)return "History limit must not be negative.";
  Long prev=null;for(int i=0;i<times.size();i++){Long v=times.get(i);if(v==null)return "Timestamp at index "+i+" is null.";if(prev!=null&&v<prev)return "Timestamps must be chronological.";prev=v;}return null;
 }
}