package com.alpharip.staffmod.autoclickpatterndetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Finds consecutive runs of at least two intervals at/below a threshold. */
public final class ClickBurstDetector{
 public List<ClickBurst> detect(List<Long> values,long threshold){List<ClickBurst> out=new ArrayList<ClickBurst>();if(values==null||threshold<0)return Collections.unmodifiableList(out);int start=-1,n=0;long sum=0,min=Long.MAX_VALUE,max=Long.MIN_VALUE;
  for(int i=0;i<=values.size();i++){boolean hit=i<values.size()&&values.get(i)!=null&&values.get(i)<=threshold;if(hit){if(start<0)start=i;long v=values.get(i);n++;sum+=v;min=Math.min(min,v);max=Math.max(max,v);}else{if(n>=2)out.add(new ClickBurst(start,n,sum,min,max));start=-1;n=0;sum=0;min=Long.MAX_VALUE;max=Long.MIN_VALUE;}}
  return Collections.unmodifiableList(out);
 }
}