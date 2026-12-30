package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.List;
/** Compares adjacent rolling windows by coefficient-of-variation delta. */
public final class ClickConsistencyChangeDetector {
 public List<ClickConsistencyChange> detect(List<ClickConsistencyWindow> windows,double threshold){
  List<ClickConsistencyChange> out=new ArrayList<ClickConsistencyChange>();if(windows==null)return out;
  double limit=Double.isNaN(threshold)||Double.isInfinite(threshold)?Double.MAX_VALUE:Math.max(0.0D,threshold);
  for(int i=1;i<windows.size();i++){double delta=Math.abs(windows.get(i).getCoefficientOfVariation()-windows.get(i-1).getCoefficientOfVariation());if(delta>=limit)out.add(new ClickConsistencyChange(i-1,i,delta));}
  return out;
 }
}
